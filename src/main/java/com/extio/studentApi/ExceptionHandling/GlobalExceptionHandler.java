package com.extio.studentApi.ExceptionHandling;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(StudentNotFoundException.class)
    public ProblemDetail handleStudentNotFound(
            StudentNotFoundException exception, HttpServletRequest request){

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND, exception.getMessage()
        );

        problem.setTitle("Student not Found");

        problem.setInstance(URI.create(request.getRequestURI()));

        return problem;

    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ProblemDetail handleEmailAlreadyExists(
            EmailAlreadyExistsException exception , HttpServletRequest request) {

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT , exception.getMessage()
        );

        problem.setTitle("this email is already used");
        problem.setInstance(URI.create(request.getRequestURI()));

        return problem;
    }


}
