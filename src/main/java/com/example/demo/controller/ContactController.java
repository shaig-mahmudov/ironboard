package com.example.demo.controller;

import com.example.demo.model.Contact;
import com.example.demo.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.http.ResponseEntity.noContent;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {
    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping
    public List<Contact> getContact() {
        return contactService.findAll();
    }

    @GetMapping("/{id}")
    public Contact getContactById(@PathVariable Long id) {
        return contactService.findById(id);
    }

    @GetMapping("/search")
    public List<Contact> getContacts(@RequestParam(required = false) String name) {
        if (name != null && !name.isBlank()) {
            return contactService.findByName(name);
        }
        return contactService.findAll();
    }

    @PutMapping("/{id}")
    public Contact fullUpdateContact(@PathVariable Long id, @Valid @RequestBody Contact contact) {
        return contactService.fullUpdate(id, contact.getName(), contact.getEmail(), contact.getPhone());
    }

    @PatchMapping("/{id}")
    public Contact partialUpdateContact(@PathVariable Long id, @RequestBody Contact contact) {
        return contactService.partialUpdate(id, contact.getName(), contact.getEmail(), contact.getPhone());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContact(@PathVariable Long id) {
        contactService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
