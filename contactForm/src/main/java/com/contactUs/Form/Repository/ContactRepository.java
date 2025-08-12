package com.contactUs.Form.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.contactUs.Form.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
