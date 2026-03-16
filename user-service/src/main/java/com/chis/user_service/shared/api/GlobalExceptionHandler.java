package com.chis.user_service.shared.api;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles validation errors triggered by @Valid on @RequestBody.
     * Collects all field-level error messages and returns them as a list.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<GenericResponse<?>> handleValidationException(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();

        log.warn("Validation failed: {}", errors);

        return ResponseEntity
                .status(HttpStatus.UNPROCESSABLE_CONTENT)
                .body(GenericResponse.createErrorResponse("VALIDATION_ERROR", errors));
    }

    /**
     * Handles malformed JSON or missing request body.
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<GenericResponse<?>> handleMessageNotReadable(HttpMessageNotReadableException ex) {
        log.warn("Malformed request body: {}", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(GenericResponse.createErrorResponse("MALFORMED_REQUEST", "Malformed or missing request body."));
    }

    /**
     * Handles unsupported HTTP methods (e.g. GET on a POST-only endpoint).
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<GenericResponse<?>> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex) {
        String message = String.format("HTTP method '%s' is not supported for this endpoint.", ex.getMethod());
        log.warn(message);

        return ResponseEntity
                .status(HttpStatus.METHOD_NOT_ALLOWED)
                .body(GenericResponse.createErrorResponse("METHOD_NOT_ALLOWED", message));
    }

    /**
     * Handles requests to non-existent resources/routes.
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<GenericResponse<?>> handleNoResourceFound(NoResourceFoundException ex) {
        log.warn("Resource not found: {}", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(GenericResponse.createErrorResponse("RESOURCE_NOT_FOUND", "The requested resource was not found."));
    }

    /**
     * Catch-all handler for any unhandled exceptions.
     * Logs the full stack trace but returns a generic message to avoid leaking internals.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<GenericResponse<?>> handleGenericException(Exception ex) {
        log.error("Unhandled exception occurred", ex);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(GenericResponse.createErrorResponse("INTERNAL_ERROR", "An unexpected error occurred. Please try again later."));
    }
}
