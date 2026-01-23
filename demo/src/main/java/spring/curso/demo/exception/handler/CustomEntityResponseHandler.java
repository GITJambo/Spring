package spring.curso.demo.exception.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import spring.curso.demo.exception.ExceptionResponse;
import spring.curso.demo.exception.ObjectNotFoundException;
import spring.curso.demo.exception.ResourceNotFoundException;
import spring.curso.demo.exception.UnsupportedMathOperationException;

import java.util.Date;

@ControllerAdvice
@RestController
public class CustomEntityResponseHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(Exception.class)
    public final ResponseEntity<ExceptionResponse> handleAllExceptions(Exception ex, WebRequest request){
        ExceptionResponse res = new ExceptionResponse(
                new Date(),
                "Não foi possível resolver a operação: " + ex.getMessage(),
                request.getDescription(false)
        );

        return new ResponseEntity<>(res, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(UnsupportedMathOperationException.class)
    public final ResponseEntity<ExceptionResponse> handleMathExceptions(UnsupportedMathOperationException ex, WebRequest request){
        ExceptionResponse res = new ExceptionResponse(
                new Date(),
                "Não foi possível resolver a operação: " + ex.getMessage(),
                request.getDescription(false)
        );

        return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public final ResponseEntity<ExceptionResponse> handleResourceNotFoundExceptions(ResourceNotFoundException ex, WebRequest request){
        ExceptionResponse res = new ExceptionResponse(
                new Date(),
                "Erro ao realizar operação: " + ex.getMessage(),
                request.getDescription(false)
        );

        return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(ObjectNotFoundException.class)
    public final ResponseEntity<ExceptionResponse> handleObjectNotFoundExceptions(ObjectNotFoundException ex, WebRequest request){
        ExceptionResponse res = new ExceptionResponse(
                new Date(),
                "Erro ao realizar operação, objeto passado não está completo: " + ex.getMessage(),
                request.getDescription(false)
        );

        return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
    }
}
