package com.codegnan.dao;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.exception.ContactNotFoundException;
import com.codegnan.model.Contact;

public class ContactDaoImpl  implements ContactDao{
	 List<Contact> contactList=new ArrayList<>();
	 
		@Override
		public void save(Contact contact) {
			contactList.add(contact); // to add employee object to a list
			
		}

		@Override
		public List<Contact> findAll() { //reterving all details 
			return contactList;
		}

		@Override
		public Contact findByPhone(String phone) throws ContactNotFoundException {
		    for(Contact c:contactList) {
		    	  if(c.getPhone()==phone) {
		    		  return c;
		    	  }
		    	
		    }
	             throw new ContactNotFoundException("Contact With Phone: "+phone+ "Not Found");
		}

		@Override
		public Contact update(Contact contact) throws ContactNotFoundException {
			for(int i=0;i<contactList.size();i++) {
				if(contactList.get(i).getPhone()==contact.getPhone()) {
					contactList.set(i, contact);
					return contact;
				}
			}
			throw new ContactNotFoundException("contact With Phone: "+contact.getPhone() +"Not found cannot update");
			
			
		}

		@Override
		public void deleteByPhone(String phone) throws ContactNotFoundException {
			boolean found=false;
			for(int i=0;i<contactList.size();i++) {
				if(contactList.get(i).getPhone()==phone) {
					contactList.remove(i);
					found=true;
					break;
				}
			}
			if(!found) {
				throw new ContactNotFoundException("Contact with phone "+phone+"not found cannot update");
			}
			
			
			
		}

	


}
