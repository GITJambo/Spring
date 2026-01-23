//package spring.curso.demo.controllers;
//
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import spring.curso.demo.converter.RequestConverter;
//import spring.curso.demo.exception.UnsupportedMathOperationException;
//import spring.curso.demo.model.Greeting;
//
//import java.util.concurrent.atomic.AtomicLong;
//
//@RestController
//@RequestMapping("/math")
//public class MathController {
//
//
//    @RequestMapping("/sum/{val1}/{val2}")
//    public double sum(
//            @PathVariable("val1") String val1,
//            @PathVariable("val2") String val2
//    ) throws Exception {
//        if (!RequestConverter.isNumeric(val1) || !RequestConverter.isNumeric(val2))
//            throw new UnsupportedMathOperationException("Parâmetros não numericos inseridos no url");
//        return RequestConverter.strToDouble(val1) + RequestConverter.strToDouble(val2);
//    }
//    @RequestMapping("/sub/{val1}/{val2}")
//    public double sub(
//            @PathVariable("val1") String val1,
//            @PathVariable("val2") String val2
//    ) throws Exception {
//        if (!RequestConverter.isNumeric(val1) || !RequestConverter.isNumeric(val2))
//            throw new UnsupportedMathOperationException("Parâmetros não numericos inseridos no url");
//        return RequestConverter.strToDouble(val1) - RequestConverter.strToDouble(val2);
//    }
//    @RequestMapping("/mul/{val1}/{val2}")
//    public double mul(
//            @PathVariable("val1") String val1,
//            @PathVariable("val2") String val2
//    ) throws Exception {
//        if (!RequestConverter.isNumeric(val1) || !RequestConverter.isNumeric(val2))
//            throw new UnsupportedMathOperationException("Parâmetros não numericos inseridos no url");
//        return RequestConverter.strToDouble(val1) * RequestConverter.strToDouble(val2);
//    }
//    @RequestMapping("/div/{val1}/{val2}")
//    public double div(
//            @PathVariable("val1") String val1,
//            @PathVariable("val2") String val2
//    ) throws Exception {
//        if (!RequestConverter.isNumeric(val1) || !RequestConverter.isNumeric(val2))
//            throw new UnsupportedMathOperationException("Parâmetros não numericos inseridos no url");
//        Double num2 = RequestConverter.strToDouble(val2);
//        if (num2 == 0)
//            throw new UnsupportedMathOperationException("Divisão por 0 não permmitida");
//
//        return RequestConverter.strToDouble(val1) / num2;
//    }
//}
