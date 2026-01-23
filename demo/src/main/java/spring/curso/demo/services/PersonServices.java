package spring.curso.demo.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring.curso.demo.controllers.v1.PersonController;
import spring.curso.demo.dto.v1.PersonDTO;
import spring.curso.demo.dto.v2.PersonDTOV2;
import spring.curso.demo.exception.ObjectNotFoundException;
import spring.curso.demo.exception.ResourceNotFoundException;
import spring.curso.demo.mapper.custom.PersonMapper;
import spring.curso.demo.model.Person;
import spring.curso.demo.repository.PersonRepository;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import static spring.curso.demo.mapper.ObjectMapper.parseListObjects;
import static spring.curso.demo.mapper.ObjectMapper.parseObject;
@Service
public class PersonServices {

//    private final AtomicLong counter = new AtomicLong();
    private Logger logger            = LoggerFactory.getLogger(PersonServices.class.getName());

	@Autowired
	PersonRepository repository;
	@Autowired
	PersonMapper converter;
	@Autowired
	private ObjectMapper objectMapper;

	public PersonDTO update(PersonDTO person) {
		if (person == null) throw new ObjectNotFoundException();
		logger.info("Updating person");
		Person foundPerson = repository.findById(person.getId()).orElseThrow(() -> new ResourceNotFoundException("Não foi possivel encontrar o id " + person.getId()));

		foundPerson.setId(      person.getId());
		foundPerson.setName(    person.getName());
		foundPerson.setSurName( person.getSurName());
		foundPerson.setAddress( person.getAddress());
		foundPerson.setGender(  person.getGender());

		PersonDTO dto = parseObject(repository.save(foundPerson), PersonDTO.class);
		addHateoasLinks(dto);

		return dto;

	}

	public void delete(Long id) {
		logger.info("Deleting person " + id);
		Person entity = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Nenhum registro encontrado para o id " + id));

		repository.delete(entity);
	}

	public PersonDTOV2 createV2(PersonDTOV2 person) {

		logger.info("Creating Person V2");
//		return parseObject(repository.save(person), PersonDTO.class);
		var entity = parseObject(person, Person.class);

		return parseObject(repository.save(entity), PersonDTOV2.class);
	}

	public PersonDTO create(PersonDTO person) {
		if (person == null) throw new ObjectNotFoundException();
		logger.info("Creating person");
		var entity = parseObject(person, Person.class);
		logger.info("teste person " + entity.getClass());

		PersonDTO dto = parseObject(repository.save(entity), PersonDTO.class);
		addHateoasLinks(dto);

		return dto;
//		return repository.save(person);
	}


	public PersonDTO findById(Long id) {
		logger.info("Finding one person");
		PersonDTO dto = parseObject(repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Não foi possivel encontrar o id " + id)), PersonDTO.class);

//		logger.info("PersonDTO: {}", objectMapper.writeValueAsString(dto));

		addHateoasLinks(dto);
		return dto;
	}

	public List<PersonDTO> findAll() {
		logger.info("Find all peeps");
		var persons = parseListObjects(repository.findAll(), PersonDTO.class);
//		persons.forEach(this::addHateoasLinks);

		return persons;
	}

	private void addHateoasLinks(PersonDTO dto) {
		dto.add(linkTo(methodOn(PersonController.class).findById(dto.getId())).withSelfRel().withType("GET"));
//		dto.add(linkTo(methodOn(PersonController.class).findById(dto.getId())).withRel("findById").withType("GET"));
		dto.add(linkTo(methodOn(PersonController.class).findAll()).withRel("findAll").withType("GET"));
		dto.add(linkTo(methodOn(PersonController.class).create(dto)).withRel("create").withType("POST"));
		dto.add(linkTo(methodOn(PersonController.class).update(dto)).withRel("update").withType("PUT"));
		dto.add(linkTo(methodOn(PersonController.class).delete(dto.getId())).withRel("delete").withType("DELETE"));
	}

//	private Person mockPerson(int i) {
//
//		Person person = new Person();
//		person.setId(counter.incrementAndGet());
//		person.setName("Firstname " + i);
//		person.setSurName("Lastname " + i);
//		person.setAddress("Some Address in Brasil");
//		person.setGender("Male");
//		return person;
//	}

}


