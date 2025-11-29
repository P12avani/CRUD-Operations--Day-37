package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.ContactDao;
import com.codegnan.dao.ContactDaoImpl;
import com.codegnan.exception.ContactNotFoundException;
import com.codegnan.model.Contact;

public class ContactServiceImpl  implements ContactService{
	ContactDao dao = new ContactDaoImpl();

	@Override
	public void addContact(Contact contact) {
		dao.save(contact);

	}

	@Override
	public List<Contact> getAllContact() {
		return dao.findAll();
	}

	@Override
	public Contact getContactByPhone(String phone) throws ContactNotFoundException {
		return dao.findByPhone(phone);
	}

	@Override
	public Contact updateContact(Contact contact) throws ContactNotFoundException {
		return dao.update(contact);
	}

	@Override
	public void deleteContact(String phone) throws ContactNotFoundException {
		dao.deleteByPhone(phone);

	}


}
