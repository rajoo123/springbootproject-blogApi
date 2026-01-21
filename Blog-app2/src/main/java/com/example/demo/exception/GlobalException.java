package com.example.demo.exception;

import com.example.demo.payloads.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.example.demo.exception.ResourceNotFoundException;

@RestControllerAdvice

public class GlobalException {


@ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<ApiResponse> GlobalExceptionHandler(ResourceNotFoundException ex){
String message = ex.getMessage();
ApiResponse apiResponse= new ApiResponse(message,false);
return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);

}

}
