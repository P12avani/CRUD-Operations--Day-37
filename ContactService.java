package com.codegnan.service;

import java.util.List;

import com.codegnan.exception.ContactNotFoundException;
import com.codegnan.model.Contact;

public interface ContactService {
	
		public void addContact(Contact contact);

		public List<Contact> getAllContact();

		public Contact getContactByPhone(String phone) throws ContactNotFoundException;

		public Contact updateContact(Contact contact) throws ContactNotFoundException;

		public void deleteContact(String phone) throws ContactNotFoundException;
	}


