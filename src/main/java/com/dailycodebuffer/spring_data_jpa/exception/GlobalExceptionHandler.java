package com.dailycodebuffer.spring_data_jpa.exception;

import com.dailycodebuffer.spring_data_jpa.dtos.ErrorRecord;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorRecord> handlesResourceNotFound(ResourceNotFoundException ex){
    ErrorRecord internalservererror= new ErrorRecord(ex.getMessage(),404,"Internal Server Error");
    return ResponseEntity.status(404).body(internalservererror);
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorRecord> handlesIllegalArgumentException(IllegalArgumentException exception){
        ErrorRecord internalservererror= new ErrorRecord(exception.getMessage(),400,"Bad Request");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(internalservererror);
    }

}
