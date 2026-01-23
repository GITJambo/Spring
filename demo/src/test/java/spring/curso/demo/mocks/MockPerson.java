package spring.curso.demo.mocks;

import spring.curso.demo.dto.v1.PersonDTO;
import spring.curso.demo.model.Person;

import java.util.ArrayList;
import java.util.List;


public class MockPerson {
    public Person mockEntity() {
        return mockEntity(0);
    }

    public PersonDTO mockDTO() {
        return mockDTO(0);
    }

    public List<Person> mockEntityList() {
        List<Person> persons = new ArrayList<Person>();
        for (int i = 0; i < 14; i++) {
            persons.add(mockEntity(i));
        }
        return persons;
    }

    public List<PersonDTO> mockDTOList() {
        List<PersonDTO> persons = new ArrayList<>();
        for (int i = 0; i < 14; i++) {
            persons.add(mockDTO(i));
        }
        return persons;
    }

    public Person mockEntity(Integer number) {
        Person person = new Person();
        person.setAddress("Address Test" + number);
        person.setName("First Name Test" + number);
        person.setSurName("Last Name Test" + number);
        person.setGender("?");
        person.setId(number.longValue());
        return person;
    }

    public PersonDTO mockDTO(Integer number) {
        PersonDTO person = new PersonDTO();
        person.setAddress("Address Test" + number);
        person.setName("First Name Test" + number);
        person.setSurName("Last Name Test" + number);
        person.setGender("?");
        person.setId(number.longValue());
        return person;
    }

}