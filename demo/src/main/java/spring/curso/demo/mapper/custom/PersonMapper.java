package spring.curso.demo.mapper.custom;

import org.springframework.stereotype.Service;
import spring.curso.demo.dto.v2.PersonDTOV2;
import spring.curso.demo.model.Person;
import java.util.Date;

@Service
public class PersonMapper {

    public static PersonDTOV2 convertPersonToDTO(Person person){
        PersonDTOV2 dto = new PersonDTOV2();
        dto.setId(      person.getId());
        dto.setName(    person.getName());
        dto.setSurName( person.getSurName());
        dto.setAddress( person.getAddress());
        dto.setGender(  person.getGender());
        dto.setBirthday(new Date());

        return dto;
    }

    public static Person convertDTOtoPerson(PersonDTOV2 personDto){
        Person person = new Person();
        person.setId(      personDto.getId());
        person.setName(    personDto.getName());
        person.setSurName( personDto.getSurName());
        person.setAddress( personDto.getAddress());
        person.setGender(  personDto.getGender());
//        person.setBirthday(personDto.getBirthday());

        return person;
    }
}
