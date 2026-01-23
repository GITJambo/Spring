package spring.curso.demo.controllers.v1;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring.curso.demo.dto.v1.PersonDTO;
import spring.curso.demo.services.PersonServices;
import spring.curso.demo.model.Person;

import java.util.List;

import static spring.curso.demo.mapper.ObjectMapper.parseObject;

@RestController
@RequestMapping("/v1/person")
@Tag(name = "", description = "Endpoints para pessoas")
public class PersonController {

    @Autowired
    private PersonServices service;
    // private PersonServices service = new PersonServices();

    @GetMapping(produces = {
        MediaType.APPLICATION_JSON_VALUE,
        MediaType.APPLICATION_XML_VALUE,
        MediaType.APPLICATION_YAML_VALUE})
    @Operation(
        summary   = "Finds all people",
        tags      = "People",
        responses = {
            @ApiResponse(description = "Success",   responseCode = "200", content = {
                @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    array     = @ArraySchema(schema = @Schema(implementation = PersonDTO.class))
            )})
        }
    )
    public List<PersonDTO> findAll() {
        return service.findAll();
    }

    @GetMapping(value = "/{id}",
        produces = {
        MediaType.APPLICATION_JSON_VALUE,
        MediaType.APPLICATION_XML_VALUE,
        MediaType.APPLICATION_YAML_VALUE}
    )
    @Operation(
        summary   = "Finds a specific person by ID",
        tags      = "People",
        responses = {
            @ApiResponse(description = "Success",   responseCode = "200",
                content = @Content(schema = @Schema(implementation = PersonDTO.class))
            )}
    )
    public PersonDTO findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }

    @PostMapping(
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = {
        MediaType.APPLICATION_JSON_VALUE,
        MediaType.APPLICATION_XML_VALUE,
        MediaType.APPLICATION_YAML_VALUE}
    )
    public PersonDTO create(@RequestBody PersonDTO person) {
        return service.create(person);
    }

    @PutMapping(
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = {
        MediaType.APPLICATION_JSON_VALUE,
        MediaType.APPLICATION_XML_VALUE,
        MediaType.APPLICATION_YAML_VALUE}
    )
    public PersonDTO update(@RequestBody PersonDTO person) {
        return service.update(person);
    }

    @DeleteMapping(value = {"/teste/{id}", "/{id}"})
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
