package org.utsav.web.popcorn.exception;

import jakarta.mail.MessagingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.utsav.web.popcorn.dto.ApiResponse;
import org.utsav.web.popcorn.enums.ResponseType;
import org.utsav.web.popcorn.exception.auth.AuthException;
import org.utsav.web.popcorn.exception.auth.UserAlreadyExistsException;
import org.utsav.web.popcorn.exception.auth.UserNotFoundException;
import org.utsav.web.popcorn.exception.movie.MovieAlreadyExistsException;
import org.utsav.web.popcorn.exception.movie.MovieException;
import org.utsav.web.popcorn.exception.movie.MovieNotFoundException;
import org.utsav.web.popcorn.exception.service.MailServiceException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Movie Exception
    @ExceptionHandler(MovieNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> movieNotFoundRuntimeExceptionHandler(Exception ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(HttpStatus.NOT_FOUND.value(), ResponseType.ERROR, ex.getLocalizedMessage(), null));
    }

    @ExceptionHandler(MovieAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Void>> movieAlreadyExistsRuntimeExceptionHandler(Exception ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse<>(HttpStatus.CONFLICT.value(), ResponseType.ERROR, ex.getLocalizedMessage(), null));
    }

    @ExceptionHandler(MovieException.class)
    public ResponseEntity<ApiResponse<Void>> movieRuntimeExceptionHandler(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), ResponseType.ERROR, ex.getLocalizedMessage(), null));
    }

    // Auth Exception
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> userNotFoundRuntimeExceptionHandler(Exception ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(HttpStatus.NOT_FOUND.value(), ResponseType.ERROR, ex.getLocalizedMessage(), null));
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Void>> userAlreadyExistsRuntimeExceptionHandler(Exception ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse<>(HttpStatus.CONFLICT.value(), ResponseType.ERROR, ex.getLocalizedMessage(), null));
    }

    @ExceptionHandler(AuthException.class)
    public ResponseEntity<ApiResponse<Void>> authRuntimeExceptionHandler(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), ResponseType.ERROR, ex.getLocalizedMessage(), null));
    }

    //mail
    @ExceptionHandler(MailServiceException.class)
    public ResponseEntity<ApiResponse<Void>> mailRuntimeExceptionHandler(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), ResponseType.ERROR, ex.getLocalizedMessage(), null));
    }

}
