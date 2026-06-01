package ir.alizadeh.bookshopapi.service.impl;

import ir.alizadeh.bookshopapi.model.entity.PersonEntity;
import ir.alizadeh.bookshopapi.repository.PersonRepository;
import ir.alizadeh.bookshopapi.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    @Override
    public PersonEntity save(PersonEntity person) {
        return personRepository.save(person);
    }

    @Override
    public PersonEntity update(PersonEntity person) {

//        personRepository.findById(person.getId()).get();   TODO: maybe NullPointer exception
//        personRepository.findById(person.getId()).orElse(new PersonEntity());   TODO: create new person
        PersonEntity updatePerson = personRepository.findById(person.getId())
                .orElseThrow(() -> new RuntimeException("not found person"));

        updatePerson.setName(person.getName());
        updatePerson.setLastName(person.getLastName());
        return personRepository.save(updatePerson);
    }

    @Override
    public PersonEntity getById(Long personId) {
        return personRepository.findById(personId).orElseThrow(() -> new RuntimeException("not found person"));
    }

    public List<PersonEntity> getAll() {
        return personRepository.findAll();
    }

    @Override
    public void delete(Long personId) {

//        personRepository.delete(person);  TODO: delete by entity

        personRepository.deleteById(personId);
    }

    @Override
    public PersonEntity getByNameAndLastName(String name, String lastName) {
        return personRepository.findByNameAndLastName(name, lastName)
                .orElseThrow(() -> new RuntimeException("not found person"));
    }

    @Override
    public PersonEntity getFirstPerson() {
        Sort sort = Sort.by(Sort.Direction.DESC, "createdDate");
        return personRepository.findTopByCreatedDateIsNotNull(sort)
                .orElseThrow(() -> new RuntimeException("not found person"));
    }

    @Override
    public List<PersonEntity> getAllPersonsSorted() {
        Sort sort = Sort.by(Sort.Direction.ASC, "createdDate");
        return personRepository.findAll(sort);
    }
}
