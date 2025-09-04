package com.GlobalExceptionHandler;

import javax.naming.NameNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice

public class GlobalException 
{
	@ExceptionHandler(NameNotFoundException.class)
	public ResponseEntity<Object> rest(NameNotFoundException z )
	{
		return new ResponseEntity<Object>(z.getMessage(),HttpStatus.ALREADY_REPORTED);
	}
	
	@ExceptionHandler(AgeNotFoundException.class)
	public ResponseEntity<Object> rest(AgeNotFoundException y )
	{
		return new ResponseEntity<Object>(y.getMessage(),HttpStatus.BAD_GATEWAY);
	}
	
	
}
