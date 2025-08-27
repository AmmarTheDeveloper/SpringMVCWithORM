package com.spring.mvc.orm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.mvc.orm.dao.UserDao;
import com.spring.mvc.orm.entities.User;

@Service
public class UserService {

	@Autowired
	private UserDao userDao;
	
	public void createUser(User user) {
		userDao.saveUser(user);
	}
	
	public User getUser(int id) {
		return userDao.getUser(id);
	}
	
}
