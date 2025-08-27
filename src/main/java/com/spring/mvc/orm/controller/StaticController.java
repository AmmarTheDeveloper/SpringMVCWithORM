package com.spring.mvc.orm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class StaticController {

	@RequestMapping(path = "/static" , method = RequestMethod.GET)
	public String static_pg() {
		return "static";
	}
	
}
