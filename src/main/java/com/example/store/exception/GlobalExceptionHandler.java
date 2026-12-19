package com.example.store.exception;

import org.aspectj.weaver.ast.Not;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.example.store.dto.ErrorResponse;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.LocalDateTime;
import java.util.Map;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(NotFoundException e){
        return build(HttpStatus.NOT_FOUND , e.getMessage() , null);
    }

    @ExceptionHandler(DuplicateNameException.class)
    public ResponseEntity<ErrorResponse> handleDuplicate(DuplicateNameException e){
        return build(HttpStatus.CONFLICT , e.getMessage() , null);
    }

    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<ErrorResponse> handleInsufficientStock(InsufficientStockException e){
        return build(HttpStatus.CONFLICT , e.getMessage() , null);
    }

    @ExceptionHandler(ResourceInUseException.class)
    public ResponseEntity<ErrorResponse> handleInUse(ResourceInUseException e) {
        return build(HttpStatus.CONFLICT, e.getMessage(), null);
    }

    @ExceptionHandler(PriceChangeTooLargeException.class)
    public ResponseEntity<ErrorResponse> handlePriceChange(PriceChangeTooLargeException e) {
        return build(HttpStatus.CONFLICT, e.getMessage(), null);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleUnreadable(HttpMessageNotReadableException e) {
        return build(HttpStatus.BAD_REQUEST, "the request body is not valid JSON", null);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleEverythingElse(RuntimeException e){
        return build(HttpStatus.INTERNAL_SERVER_ERROR , "something went wrong on our side" , null);
    }

    private ResponseEntity<ErrorResponse> build(HttpStatus status , String message , Map<String,String> fields){
        ErrorResponse body = new ErrorResponse(
                status.value(), status.getReasonPhrase(), message, fields, LocalDateTime.now());
        return ResponseEntity.status(status).body(body);
    }
}
