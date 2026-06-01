package ir.alizadeh.bookshopapi.service;


import ir.alizadeh.bookshopapi.model.entity.PersonEntity;

import java.util.List;

public interface PersonService {

    PersonEntity save(PersonEntity person);

    PersonEntity getById(Long id);

    List<PersonEntity> getAll();

    PersonEntity update(PersonEntity person);

    void delete(Long id);

    PersonEntity getByNameAndLastName(String name, String lastName);

    PersonEntity getFirstPerson();

    List<PersonEntity> getAllPersonsSorted();
}