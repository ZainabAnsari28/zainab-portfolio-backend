package com.contactform.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.contactform.Model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Integer> {
}
