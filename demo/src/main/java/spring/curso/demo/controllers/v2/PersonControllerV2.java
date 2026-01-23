//package spring.curso.demo.controllers.v2;
//
//import org.springframework.http.MediaType;
//import org.springframework.web.bind.annotation.*;
//import spring.curso.demo.dto.v1.PersonDTO;
//import spring.curso.demo.dto.v2.PersonDTOV2;
//import spring.curso.demo.model.Person;
//import spring.curso.demo.services.PersonServices;
//
//@RestController
//@RequestMapping("/v2/person")
//public class PersonControllerV2 {
//    protected final PersonServices personServices;
//    public PersonControllerV2(PersonServices personServices) { this.personServices = personServices;}
//
//    @PostMapping(
//            consumes = MediaType.APPLICATION_JSON_VALUE,
//            produces = MediaType.APPLICATION_JSON_VALUE
//    )
//    public PersonDTOV2 createV2(@RequestBody PersonDTOV2 person){
//        return personServices.createV2(person);
//    }
//}
