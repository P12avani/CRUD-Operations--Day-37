package com.codegnan.controller;
	import java.util.List;

	import com.codegnan.exception.ContactNotFoundException;
	import com.codegnan.model.Contact;
	import com.codegnan.service.ContactService;
	import com.codegnan.service.ContactServiceImpl;

	public class ContactController {

	    public static void main(String[] args) throws ContactNotFoundException {

	        ContactService service = new ContactServiceImpl();

	        // add contacts
	        service.addContact(new Contact("Lasya", "9991110001","lasya@gmail.com"));
	        service.addContact(new Contact("Lucky", "9991110002", "lucky@gmail.com"));
	        service.addContact(new Contact("Naveen","9991110003", "naveen@gmail.com"));
	        service.addContact(new Contact("Pavani","9991110004", "pavani@gmail.com"));
	        service.addContact(new Contact("Renuka","9991110005", "renuka@gmail.com"));

	        System.out.println("Contacts added successfully");
	        System.out.println("All contacts");
	        System.out.println("---------------------------------------");
	        List<Contact> contacts = service.getAllContact();
	        for (Contact c : contacts) {
	            System.out.println(c);
	        }

	        // get contact by phone "9991110002"
	        String searchPhone = "9991110002";
	        System.out.println("\nFetching Contact with Phone: " + searchPhone);
	        try {
	            Contact fetchedContact = service.getContactByPhone(searchPhone);
	            System.out.println(fetchedContact);
	        } catch (ContactNotFoundException e) {
	            e.printStackTrace();
	        }

	        // update the contact with phone "9991110003"
	        System.out.println("\nUpdate the Contact with Phone: 9991110003");
	        try {
	            Contact updated = service.updateContact(new Contact("Karthik","9991110003", "karthik_new@gmail.com"));
	            System.out.println("Updated Contact : " + updated);
	        } catch (ContactNotFoundException e) {
	            e.printStackTrace();
	        }

	        // delete contact with phone "9991110001"
	        try {
	            service.deleteContact("9991110001");
	            System.out.println("\nContact deleted successfully");
	        } catch (ContactNotFoundException e) {
	            e.printStackTrace();
	        }

	        System.out.println("\nAfter all modifications contact list");
	        System.out.println("-------------------------------");
	        List<Contact> finalContacts = service.getAllContact();
	        for (Contact c : finalContacts) {
	            System.out.println(c);
	        }
	    }

}

