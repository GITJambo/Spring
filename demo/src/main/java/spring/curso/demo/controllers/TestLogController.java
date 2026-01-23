//package spring.curso.demo.controllers;
//
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//import spring.curso.demo.services.PersonServices;
//
//@RestController
//public class TestLogController {
//    private Logger logger = LoggerFactory.getLogger(PersonServices.class.getName());
//    @GetMapping("/log")
//    public String testLog(){
//        logger.info("INFO LOG TEST <>>>>");
//        logger.debug("DEBUG LOG TEST <>>>>");
//        logger.warn("WARN LOG TEST <>>>>");
//        logger.error("ERROR LOG TEST <>>>>");
//        return "Logs Generated";
//    }
//}
