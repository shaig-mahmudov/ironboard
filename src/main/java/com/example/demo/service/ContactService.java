package com.example.demo.service;

import com.example.demo.model.Contact;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ContactService {

    private final Map<Long, Contact> contacts = new HashMap<>();
    private Long nextId = 1L;

    public ContactService() {
        Contact testContact = new Contact(1L, "Test", "test@mail.com","+9944545455");
        Contact testContact1 = new Contact(2L, "Test1", "test1@mail.com","+3434553463");
        Contact testContact2 = new Contact(3L, "Test2", "test2@mail.com","+1243342424");

        contacts.put(testContact.getId(), testContact);
        contacts.put(testContact1.getId(), testContact1);
        contacts.put(testContact2.getId(), testContact2);
    }

    public List<Contact> findAll() {
        return new ArrayList<>(contacts.values());
    }

    public Contact findById(Long id) {
        return contacts.get(id);
    }

    public List<Contact> findByName(String name) {
        List<Contact> filtered = new ArrayList<>();
        String lowerName = name.toLowerCase();
        for (Contact c: contacts.values()) {
            if (c.getName().toLowerCase().contains(lowerName)) {
                filtered.add(c);
            }
        }
        return filtered;
    }

    public Contact create(String name, String email, String phone) {
        Contact contact = new Contact(nextId++, name, email, phone);
        contacts.put(contact.getId(), contact);
        return contact;
    }

    public Contact fullUpdate(Long id, String name, String email, String number) {
        Contact contact = findById(id);

        contact.setName(name);
        contact.setEmail(email);
        contact.setPhone(number);

        return contact;
    }

    public Contact partialUpdate(Long id, String name, String email, String number) {
        Contact existingContact = findById(id);

        if (name != null) {
            existingContact.setName(name);
        }
        if (email != null) {
            existingContact.setEmail(email);
        }
        if (number != null) {
            existingContact.setPhone(number);
        }

        return existingContact;
    }

    public void delete(Long id) {
        findById(id);
        contacts.remove(id);
    }
}
