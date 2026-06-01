package ir.alizadeh.bookshopapi.exception;

import lombok.RequiredArgsConstructor;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Collections;
import java.util.List;

@RestControllerAdvice
@RequiredArgsConstructor
public class ExceptionController {

    private final MessageSourceAccessor messageSource;

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<List<ExceptionResponse>> handlerRuleException(BusinessException exception) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Collections.singletonList(ruleExceptionToExceptionResponse(exception)));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ExceptionResponse>> handlerMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(methodArgumentNotValidExceptionToExceptionResponse(exception));
    }

    private List<ExceptionResponse> methodArgumentNotValidExceptionToExceptionResponse(MethodArgumentNotValidException exception) {
        return exception.getFieldErrors().stream()
                .map(error -> ExceptionResponse.builder()
                        .message(error.getDefaultMessage())
                        .code(error.getField())
                        .build()).toList();
    }

    private ExceptionResponse ruleExceptionToExceptionResponse(BusinessException exception) {
        return ExceptionResponse.builder()
                .message(messageSource.getMessage(exception.getMessage()))
                .code(exception.getMessage())
                .build();
    }
}
