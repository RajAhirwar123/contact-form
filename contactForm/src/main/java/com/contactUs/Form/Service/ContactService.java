package com.contactUs.Form.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.contactUs.Form.Repository.ContactRepository;
import com.contactUs.Form.model.Contact;

@Service
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    public Contact saveContact(Contact contact) {
        return contactRepository.save(contact);
    }
    public void deleteContact(Long id) {
        contactRepository.deleteById(id);
    }
}