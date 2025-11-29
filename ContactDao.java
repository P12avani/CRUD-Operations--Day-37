package com.codegnan.dao;

import java.util.List;

import com.codegnan.exception.ContactNotFoundException;
import com.codegnan.model.Contact;

public interface ContactDao {
	public void save(Contact contact);//create or save employee
	 public List<Contact> findAll();//show all employees
	 
	 //search the employee by id
	 public Contact findByPhone(String phone)throws ContactNotFoundException;
	 
	 //update the employee through id
	 public Contact update(Contact contact)throws ContactNotFoundException;
	 
	 //delete the employee using id
	 public void deleteByPhone(String phone)throws ContactNotFoundException;

}


