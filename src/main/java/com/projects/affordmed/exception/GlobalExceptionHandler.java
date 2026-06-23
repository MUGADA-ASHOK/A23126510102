package com.projects.affordmed.exception;

import com.projects.affordmed.dto.ErrorResponse;
import com.projects.affordmed.logging.Logger;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private ErrorResponse buildResponse(HttpStatus status, String message, HttpServletRequest request) {
        return ErrorResponse.builder()
                .statusCode(status.value())
                .error(status.getReasonPhrase())
                .message(message)
                .timestamp(LocalDateTime.now())
                .path(request.getRequestURI())
                .build();
    }
    @ExceptionHandler(NoDepotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoDepotFound(
            NoDepotFoundException ex,
            HttpServletRequest request
    ) {

        Logger.log(
                "backend",
                "error",
                "handler",
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(buildResponse(
                        HttpStatus.NOT_FOUND,
                        ex.getMessage(),
                        request
                ));
    }
    @ExceptionHandler(NoVehicleTasksFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoVehicleTasks(
            NoVehicleTasksFoundException ex,
            HttpServletRequest request
    ) {

        Logger.log(
                "backend",
                "error",
                "handler",
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(buildResponse(
                        HttpStatus.NOT_FOUND,
                        ex.getMessage(),
                        request
                ));
    }

    @ExceptionHandler(InvalidMechanicHoursException.class)
    public ResponseEntity<ErrorResponse> handleInvalidHours(
            InvalidMechanicHoursException ex,
            HttpServletRequest request
    ) {

        Logger.log(
                "backend",
                "error",
                "handler",
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildResponse(
                        HttpStatus.BAD_REQUEST,
                        ex.getMessage(),
                        request
                ));
    }

    @ExceptionHandler(SchedulingException.class)
    public ResponseEntity<ErrorResponse> handleScheduling(
            SchedulingException ex,
            HttpServletRequest request
    ) {

        Logger.log(
                "backend",
                "fatal",
                "handler",
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(buildResponse(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        ex.getMessage(),
                        request
                ));
    }
    @ExceptionHandler(HttpClientErrorException.Unauthorized.class)
    public ResponseEntity<ErrorResponse> handleUnauthorized(
            HttpClientErrorException.Unauthorized ex,
            HttpServletRequest request
    ) {

        Logger.log(
                "backend",
                "error",
                "external-api",
                "Unauthorized access to Affordmed API"
        );

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(buildResponse(
                        HttpStatus.UNAUTHORIZED,
                        ex.getMessage(),
                        request
                ));
    }

    @ExceptionHandler(HttpClientErrorException.Forbidden.class)
    public ResponseEntity<ErrorResponse> handleForbidden(
            HttpClientErrorException.Forbidden ex,
            HttpServletRequest request
    ) {

        Logger.log(
                "backend",
                "error",
                "external-api",
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(buildResponse(
                        HttpStatus.FORBIDDEN,
                        ex.getMessage(),
                        request
                ));
    }

    @ExceptionHandler(HttpClientErrorException.NotFound.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            HttpClientErrorException.NotFound ex,
            HttpServletRequest request
    ) {

        Logger.log(
                "backend",
                "error",
                "external-api",
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(buildResponse(
                        HttpStatus.NOT_FOUND,
                        ex.getMessage(),
                        request
                ));
    }

    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<ErrorResponse> handleConnectionFailure(
            ResourceAccessException ex,
            HttpServletRequest request
    ) {

        Logger.log(
                "backend",
                "fatal",
                "external-api",
                "External API unavailable"
        );

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(buildResponse(
                        HttpStatus.SERVICE_UNAVAILABLE,
                        "Unable to connect to external service",
                        request
                ));
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErrorResponse> handleNullPointer(
            NullPointerException ex,
            HttpServletRequest request
    ) {

        Logger.log(
                "backend",
                "error",
                "service",
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(buildResponse(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        "Unexpected null value encountered",
                        request
                ));
    }

    @ExceptionHandler(IndexOutOfBoundsException.class)
    public ResponseEntity<ErrorResponse> handleIndex(
            IndexOutOfBoundsException ex,
            HttpServletRequest request
    ) {

        Logger.log(
                "backend",
                "error",
                "service",
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildResponse(
                        HttpStatus.BAD_REQUEST,
                        ex.getMessage(),
                        request
                ));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(
            IllegalArgumentException ex,
            HttpServletRequest request
    ) {

        Logger.log(
                "backend",
                "error",
                "service",
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildResponse(
                        HttpStatus.BAD_REQUEST,
                        ex.getMessage(),
                        request
                ));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(
            Exception ex,
            HttpServletRequest request
    ) {

        Logger.log(
                "backend",
                "fatal",
                "handler",
                ex.getClass().getSimpleName()
                        + " : "
                        + ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(buildResponse(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        "An unexpected error occurred",
                        request
                ));
    }
}
