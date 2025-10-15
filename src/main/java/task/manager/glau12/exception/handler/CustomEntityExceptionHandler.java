package task.manager.glau12.exception.handler;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import task.manager.glau12.exception.BadRequestException;
import task.manager.glau12.exception.NotFoundException;
import task.manager.glau12.exception.exceptionResponse.ExceptionResponse;
import task.manager.glau12.exception.exceptionResponse.ExceptionResponseValidation;
import task.manager.glau12.utils.DateFormated;

import java.util.ArrayList;
import java.util.List;

@Configuration
@ControllerAdvice
public class CustomEntityExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponseValidation> handlerValidation(MethodArgumentNotValidException ex) {
        List<String> erros = new ArrayList<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            String mensagem = error.getField() + " : " + error.getDefaultMessage();
            erros.add(mensagem);
        }

        ExceptionResponseValidation response = new ExceptionResponseValidation("Erro de validação", erros, DateFormated.data());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ExceptionResponse> handlerNotFound(WebRequest request, Exception ex) {
        ExceptionResponse response = new ExceptionResponse(ex.getMessage(), request.getDescription(false), DateFormated.data());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ExceptionResponse> handlerIllegalArgument(WebRequest request, Exception ex) {
        ExceptionResponse response = new ExceptionResponse(ex.getMessage(), request.getDescription(false), DateFormated.data());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
