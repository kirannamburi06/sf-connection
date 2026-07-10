package com.kiran.SFConnection.exception;

import com.sforce.ws.ConnectionException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException e) {

        log.warn("Request validation failed: {}", e.getMessage());

        List<String> messages = e.getBindingResult().getFieldErrors().stream()
                .map(this::toFriendlyValidationMessage)
                .distinct()
                .collect(Collectors.toList());

        String message = messages.isEmpty()
                ? "Please check the form and try again."
                : String.join(" ", messages);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", message));

    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(RuntimeException e) {

        log.error("Unhandled runtime exception", e);

        HttpStatus status = resolveStatus(e);

        return ResponseEntity.status(status).body(Map.of("message", resolveMessage(e)));

    }

    @ExceptionHandler(ConnectionException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(ConnectionException e) {

        log.error("Salesforce connection error", e);

        return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                .body(Map.of("message", "We could not connect to Salesforce right now. Please try again."));

    }

    private HttpStatus resolveStatus(RuntimeException e) {
        String message = e.getMessage() == null ? "" : e.getMessage().toLowerCase();

        if (message.contains("not found") || message.contains("not registered") || message.contains("pending org")) {
            return HttpStatus.NOT_FOUND;
        }

        return HttpStatus.INTERNAL_SERVER_ERROR;
    }

    private String resolveMessage(RuntimeException e) {
        String message = e.getMessage() == null ? "" : e.getMessage().toLowerCase();

        if (message.contains("not found") || message.contains("not registered") || message.contains("pending org")) {
            return "The requested org could not be found.";
        }

        return "Something went wrong while processing your request. Please try again later.";
    }

    private String toFriendlyValidationMessage(org.springframework.validation.FieldError fieldError) {
        return switch (fieldError.getField()) {
            case "orgName" -> "Please enter an org name.";
            case "orgType" -> "Please select an org type.";
            case "authEndpoint" -> "Please provide a valid auth endpoint.";
            default -> "Please correct the highlighted fields and try again.";
        };
    }

}
