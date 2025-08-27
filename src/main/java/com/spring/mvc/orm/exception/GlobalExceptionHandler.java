package com.spring.mvc.orm.exception;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.NoHandlerFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ResponseStatus(value = HttpStatus.NOT_FOUND)
	@ExceptionHandler(value = NoHandlerFoundException.class)
	public String HandleHandlerException(NoHandlerFoundException ex, Model m) {
		m.addAttribute("error","Requested page: " + ex.getRequestURL() + "Not Found");
		
		return "img_error";
	}
	
	@ExceptionHandler(value = Exception.class)
	public String HandleGlobalException(Exception e,Model m) {
		m.addAttribute("error","Global Exception Handler: " + e.getMessage());
		return "img_error";
	}
	
}
