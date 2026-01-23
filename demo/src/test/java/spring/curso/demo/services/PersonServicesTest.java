package spring.curso.demo.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import spring.curso.demo.mocks.MockPerson;
import spring.curso.demo.model.Person;
import spring.curso.demo.repository.PersonRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ExtendWith(MockitoExtension.class)
class PersonServicesTest {
    @InjectMocks
    PersonServices service;

    MockPerson input;

    @Mock
    PersonRepository repository;


    @BeforeEach
    void setUp() {
        input = new MockPerson();
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void update() {
    }

    @Test
    void delete() {
        Person person = input.mockEntity(1);
        person.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(person));

        service.delete(1L);
        verify(repository, times(1)).findById(anyLong());
        verify(repository, times(1)).delete(any(Person.class));
        verifyNoMoreInteractions(repository);

    }

    @Test
    void create() {
        Person person = input.mockEntity(1);
        person.setId(1L);
    }

    @Test
    void findById() {
        Person person = input.mockEntity(1);
        person.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(person));
        var result = service.findById(1L);

        assertNotNull(result);
        assertNotNull(result.getId());
        assertNotNull(result.getLinks());
        assertTrue(result.getLinks()
                .stream()
                .anyMatch(link ->  link.getRel().value().equals("self")
                    && link.getHref().endsWith("v1/person/1")
                    && link.getType() != null
                    && link.getType().equals("GET")));
        //TODO: implementar para todos os links

        assertEquals("Address Test1", person.getAddress());
        assertEquals("First Name Test1", person.getName());
        assertEquals("Last Name Test1", person.getSurName());
        assertEquals("?", person.getGender());

    }

    @Test
    void findAll() {
    }
}