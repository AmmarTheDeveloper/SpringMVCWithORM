package com.spring.mvc.orm.controller;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.spring.mvc.orm.entities.Student;

@Controller
public class FormController {
	
// in spring 6+ with jakarta, dob is not automatically converted to string in javax there was implicit converter so using converting explicitly using @initbinder in controller //	in spring 6+ with jakarta, dob is not automatically converted to string in javax there was implicit converter so using converting explicitly using @initbinder
	@InitBinder
	public void initBinder(WebDataBinder binder) {
	       SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	        dateFormat.setLenient(false);

	        // Register the CustomDateEditor
	        binder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, true));
	}

	@RequestMapping("/form")
	public String getForm() {
		return "ComplexForm";
	}
	
	@RequestMapping(path = "/form",method = RequestMethod.POST)
	public String form(@ModelAttribute("student") Student student,BindingResult result,Model m) {
		
		if(result.hasErrors()) {
			return "ComplexForm";
		}
		
		m.addAttribute("student",student);
		return "form_success";
	}
	
}
