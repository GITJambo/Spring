package spring.curso.demo;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import spring.curso.demo.dto.v1.PersonDTO;
import spring.curso.demo.mocks.MockPerson;
import spring.curso.demo.model.Person;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static spring.curso.demo.mapper.ObjectMapper.parseListObjects;
import static spring.curso.demo.mapper.ObjectMapper.parseObject;
import java.util.List;


public class ObjectMapperTests {
    spring.curso.demo.mocks.MockPerson inputObject;

    @BeforeEach
    public void setUp() {
        inputObject = new MockPerson();
    }

    @Test
    public void parseEntityToDTOTest() {
        PersonDTO output = parseObject(inputObject.mockEntity(), PersonDTO.class);
        assertEquals(Long.valueOf(0L), output.getId());
        assertEquals("First Name Test0", output.getName());
        assertEquals("Last Name Test0", output.getSurName());
        assertEquals("Address Test0", output.getAddress());
        assertEquals("?", output.getGender());
    }

    @Test
    public void parseEntityListToDTOListTest() {
        List<PersonDTO> outputList = parseListObjects(inputObject.mockEntityList(), PersonDTO.class);
        PersonDTO outputZero = outputList.get(0);

        assertEquals(Long.valueOf(0L), outputZero.getId());
        assertEquals("First Name Test0", outputZero.getName());
        assertEquals("Last Name Test0", outputZero.getSurName());
        assertEquals("Address Test0", outputZero.getAddress());
        assertEquals("?", outputZero.getGender());

        PersonDTO outputSeven = outputList.get(7);

        assertEquals(Long.valueOf(7L), outputSeven.getId());
        assertEquals("First Name Test7", outputSeven.getName());
        assertEquals("Last Name Test7", outputSeven.getSurName());
        assertEquals("Address Test7", outputSeven.getAddress());
        assertEquals("?", outputSeven.getGender());

        PersonDTO outputTwelve = outputList.get(12);

        assertEquals(Long.valueOf(12L), outputTwelve.getId());
        assertEquals("First Name Test12", outputTwelve.getName());
        assertEquals("Last Name Test12", outputTwelve.getSurName());
        assertEquals("Address Test12", outputTwelve.getAddress());
        assertEquals("?", outputTwelve.getGender());
    }

    @Test
    public void parseDTOToEntityTest() {
        Person output = parseObject(inputObject.mockDTO(), Person.class);
        assertEquals(Long.valueOf(0L), output.getId());
        assertEquals("First Name Test0", output.getName());
        assertEquals("Last Name Test0", output.getSurName());
        assertEquals("Address Test0", output.getAddress());
        assertEquals("?", output.getGender());
    }

    @Test
    public void parserDTOListToEntityListTest() {
        List<Person> outputList = parseListObjects(inputObject.mockDTOList(), Person.class);
        Person outputZero = outputList.get(0);

        assertEquals(Long.valueOf(0L), outputZero.getId());
        assertEquals("First Name Test0", outputZero.getName());
        assertEquals("Last Name Test0", outputZero.getSurName());
        assertEquals("Address Test0", outputZero.getAddress());
        assertEquals("?", outputZero.getGender());

        Person outputSeven = outputList.get(7);

        assertEquals(Long.valueOf(7L), outputSeven.getId());
        assertEquals("First Name Test7", outputSeven.getName());
        assertEquals("Last Name Test7", outputSeven.getSurName());
        assertEquals("Address Test7", outputSeven.getAddress());
        assertEquals("?", outputSeven.getGender());

        Person outputTwelve = outputList.get(12);

        assertEquals(Long.valueOf(12L), outputTwelve.getId());
        assertEquals("First Name Test12", outputTwelve.getName());
        assertEquals("Last Name Test12", outputTwelve.getSurName());
        assertEquals("Address Test12", outputTwelve.getAddress());
        assertEquals("?", outputTwelve.getGender());
    }
}