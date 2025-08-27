package com.spring.mvc.orm.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@Controller
public class ExceptionHandling {

	@RequestMapping("/exception")
	public String myException() {
		int a = 10 / 0;
		return "static";
	}
	
	@RequestMapping("/exception2")
	public String myException2() {
		Integer i = Integer.parseInt("Ammar");
		return "static";
	}
	
	@RequestMapping("/exception3")
	public String myException3()  {
		Integer i = null;
		i.toString();
		return "nullpage";
	}
	
	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler({NumberFormatException.class,ArithmeticException.class})
	public String exceptionHandlerNumberFormat(Exception ex, Model m) {
		m.addAttribute("error","NumberFormat or Arithmetic Exception occured: " + ex.getMessage());
		return "img_error";
	}
	
	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(value = NullPointerException.class)
	public String exceptionHandlerNullPointer(Model m) {
		m.addAttribute("error","Null Pointer Exception");
		return "img_error";
	}
	
	
// removed this because after i have created global exception handler for handling exceptions which are not handled by controller themselves
//	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
//	@ExceptionHandler(value = Exception.class)
//	public String exceptionHandler(Model m) {
//		m.addAttribute("error","exception occured");
//		return "img_error";
//	}
	
}
