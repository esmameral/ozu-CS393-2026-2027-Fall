package com.ozyegin.banking.advices;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ozyegin.banking.exception.MissingFieldsException;
import com.ozyegin.banking.model.ErrorDetails;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MissingFieldsException.class)
    public ErrorDetails handleMissingFieldsException(MissingFieldsException e) {
        ErrorDetails d = new ErrorDetails();
        d.setStatusCode(HttpStatus.BAD_REQUEST.value()); // 400
        d.setDetails("Required fields are missing");
        d.setException(e.getMessage()); 
        return d;
    }
	
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(Exception.class)
	public ErrorDetails handleGenericExceptions(Exception e) {
		ErrorDetails d=new ErrorDetails();
		d.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
		d.setDetails("An error occured");
		d.setException(e.getMessage());
		return d;		
	}
}
