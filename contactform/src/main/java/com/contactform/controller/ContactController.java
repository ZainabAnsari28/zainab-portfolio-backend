package com.contactform.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.contactform.Model.Contact;
import com.contactform.service.ContactService;

@RestController
@RequestMapping("/contact")
public class ContactController {

    @Autowired
    private ContactService contactService;

    @PostMapping
    public ResponseEntity<String> submitContactForm(@RequestBody Contact contact) {
        try {
            contactService.saveContact(contact);
            System.out.println("Mail sent successfully");
            return ResponseEntity.ok("Contact form submitted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Mail failed");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to send email.");
        }
    }

}
