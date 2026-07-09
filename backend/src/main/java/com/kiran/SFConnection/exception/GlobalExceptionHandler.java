package com.kiran.SFConnection.exception;

import com.sforce.ws.ConnectionException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<?> handleRuntimeException(RuntimeException e) {

        log.error(e.getMessage());

        return ResponseEntity.status(500).body(e.getMessage());

    }

    @ExceptionHandler(ConnectionException.class)
    public ResponseEntity<?> handleRuntimeException(ConnectionException e) {

        log.error(e.getMessage());

        return ResponseEntity.status(500).body(e.getMessage());

    }

}
