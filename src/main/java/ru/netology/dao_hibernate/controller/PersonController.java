package ru.netology.dao_hibernate.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.dao_hibernate.model.Person;
import ru.netology.dao_hibernate.repository.PersonRepository;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @GetMapping("/by-city")
    public List<Person> getByCity(@RequestParam String city) {
        return personRepository.findByCityOfLiving(city);
    }

    @GetMapping("/age-less-than")
    public List<Person> getByAgeLessThan(@RequestParam Integer age) {
        return personRepository.findById_AgeLessThanOrderById_AgeAsc(age);
    }

    @GetMapping("/by-name-surname")
    public ResponseEntity<Person> getByNameAndSurname(
            @RequestParam String name,
            @RequestParam String surname) {
        return personRepository.findById_NameAndId_Surname(name, surname)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}