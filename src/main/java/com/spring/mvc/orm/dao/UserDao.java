package com.spring.mvc.orm.dao;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.spring.mvc.orm.entities.User;

@Repository
public class UserDao {

	@Autowired
	private SessionFactory sessionFactory;
	
	@Transactional
	public void saveUser(User user) {
		sessionFactory.getCurrentSession().persist(user);
	}
	
	@Transactional
	public User getUser(int id) {
		return sessionFactory.getCurrentSession().get(User.class,id);
	}

}
