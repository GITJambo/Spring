package spring.curso.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.curso.demo.model.Person;

public interface PersonRepository extends JpaRepository<Person, Long> {

}
