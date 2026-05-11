package ru.netology.dao_hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.netology.dao_hibernate.model.Person;
import ru.netology.dao_hibernate.model.PersonId;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {

    List<Person> findByCityOfLiving(String city);

    List<Person> findById_AgeLessThanOrderById_AgeAsc(Integer age);

    Optional<Person> findById_NameAndId_Surname(String name, String surname);
}