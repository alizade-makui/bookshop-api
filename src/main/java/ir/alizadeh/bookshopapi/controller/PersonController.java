package ir.alizadeh.bookshopapi.controller;

import ir.alizadeh.bookshopapi.model.entity.PersonEntity;
import ir.alizadeh.bookshopapi.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;

    @GetMapping("/get-all")
    public ResponseEntity<List<PersonEntity>> findAll() {
        return ResponseEntity.ok(personService.getAll());
    }

    @GetMapping
    public ResponseEntity<PersonEntity> getById(@RequestParam Long personId) {
        return ResponseEntity.ok(personService.getById(personId));
    }

    @GetMapping("/get-by-info")
    public ResponseEntity<PersonEntity> getByNameAndLastName(@RequestParam String name, @RequestParam String lastName) {
        return ResponseEntity.ok(personService.getByNameAndLastName(name, lastName));
    }

    @GetMapping("/get-first")
    public ResponseEntity<PersonEntity> update() {
        return ResponseEntity.ok(personService.getFirstPerson());
    }

    @GetMapping("/get-sorted-persons")
    public ResponseEntity<List<PersonEntity>> getAllPersonSorted() {
        return ResponseEntity.ok(personService.getAllPersonsSorted());
    }

    @PostMapping("/save")
    public ResponseEntity<PersonEntity> save(@RequestBody PersonEntity person) {
        return ResponseEntity.ok(personService.save(person));
    }

    @PutMapping("/update")
    public ResponseEntity<PersonEntity> update(@RequestBody PersonEntity person) {
        return ResponseEntity.ok(personService.update(person));
    }

    @DeleteMapping()
    public ResponseEntity<Void> delete(@RequestParam Long personId) {
        personService.delete(personId);
        return ResponseEntity.noContent().build();
    }
}
