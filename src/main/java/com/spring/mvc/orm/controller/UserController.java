package com.spring.mvc.orm.controller;

import java.io.IOException;
import java.io.PrintWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.spring.mvc.orm.entities.User;
import com.spring.mvc.orm.service.UserService;

import jakarta.servlet.http.HttpServletResponse;

@Controller
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	UserService userService;

	@RequestMapping("")
	public String register_user_page() {
		System.out.println("working");
		return "register_user";
	}
	
	@RequestMapping(path = "",method = RequestMethod.POST)
	public String register_user(@ModelAttribute("user") User user, Model model) {
		
		userService.createUser(user);
		model.addAttribute("msg","inserted successfully");
		return "success";
		
	}
	
	@RequestMapping("{user_id}")
	public String get_user(@PathVariable("user_id") int id, Model m,HttpServletResponse rs) throws IOException {
		
		User user = userService.getUser(id);
		
		if(user == null) {
				m.addAttribute("error","No User Found");
				return "img_error";
		}
		
		m.addAttribute("user",user);
		return "user";
	}

}
