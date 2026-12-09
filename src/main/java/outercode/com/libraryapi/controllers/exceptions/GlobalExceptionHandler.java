package outercode.com.libraryapi.controllers.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import outercode.com.libraryapi.dto.messages.ErrorResponse;
import outercode.com.libraryapi.dto.messages.InputError;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public ErrorResponse handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
        List<FieldError> fieldErrors = exception.getFieldErrors();
        var listErrors = fieldErrors.stream()
                .map(e -> new InputError(e.getField(), e.getDefaultMessage())).toList();
        return new ErrorResponse(HttpStatus.UNPROCESSABLE_CONTENT.value(), "Erro de validação", listErrors);
    }
}
