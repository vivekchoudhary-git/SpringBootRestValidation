package com.vivekSpringBootRest.exception;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<Object> handleConstraintViolationException(ConstraintViolationException ex) {
		
	Set<ConstraintViolation<?>> constraintViolations = ex.getConstraintViolations();
	
	Map<String, String> errorMap = new LinkedHashMap<>();
		
	for(ConstraintViolation<?> q : constraintViolations) {
		
		String field = q.getPropertyPath().toString();
		String message = q.getMessage();
		errorMap.put(field, message);
		
	}
		
		return new ResponseEntity<>(errorMap, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Object> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
		
	  List<ObjectError> allErrors = ex.getBindingResult().getAllErrors();
	  
	  Map<String, String> errorMap= new LinkedHashMap<>();
	  
	  // for loop using stream done by becoder youtube
	  
//	  allErrors.stream().forEach(er->{
		  
//		  String message = er.getDefaultMessage();
		  
//		String field =  ((FieldError) (er)).getField();            // learn more about this syntax
		
//		errorMap.put(field, message);
		
//	  });
	  
	  // traditional way of doing the same work
	  
	    for (ObjectError er : allErrors) {
           String message = er.getDefaultMessage();
           String field = ((FieldError) er).getField();                // learn more about this syntax
          errorMap.put(field, message);
       }
	  
	  
	  
		return new ResponseEntity<>(errorMap, HttpStatus.BAD_REQUEST);
	}
	
	
	
}
