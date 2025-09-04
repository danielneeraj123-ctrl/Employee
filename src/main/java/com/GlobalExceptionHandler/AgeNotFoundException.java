package com.GlobalExceptionHandler;

public class AgeNotFoundException extends Exception 
{
	public AgeNotFoundException(String age)
	{
		super(age);
	}
}
