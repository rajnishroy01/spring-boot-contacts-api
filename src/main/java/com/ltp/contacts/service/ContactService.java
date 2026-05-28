package com.ltp.contacts.service;

import java.util.List;

import com.ltp.contacts.pojo.Contact;

public interface ContactService {

    Contact getContactById(String id);
    void addContact(Contact contact);
    public Contact updateContact(String id,Contact contact);
    void deleteContact(String id);
    List<Contact> getAll();
}
