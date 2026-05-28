package com.ltp.contacts.service;

import java.util.List;
import java.util.stream.IntStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ltp.contacts.pojo.Contact;
import com.ltp.contacts.repository.ContactRepository;

@Service
public class ContactServiceImpl implements ContactService {

    @Autowired
    private ContactRepository contactRepository;
    

    private int findIndexById(String id) {
        return IntStream.range(0, contactRepository.getContacts().size())
            .filter(index -> contactRepository.getContacts().get(index).getId().equals(id))
            .findFirst()
            .orElseThrow();
    }

    @Override
    public Contact getContactById(String id) {
       int index= findIndexById(id);
       return  contactRepository.getContact(index);
    }

    @Override
    public void addContact(Contact contact) {
         contactRepository.saveContact(contact);

    }

    @Override
    public Contact updateContact(String id ,Contact contact) {
        int index =findIndexById(id);
        contactRepository.updateContact(index, contact);
        return contact; 
    }

    @Override
    public void deleteContact(String id) {
       int index =findIndexById(id);
     contactRepository.deleteContact(index);
    }

    @Override
    public List<Contact> getAll() {
        // TODO Auto-generated method stub
       return  contactRepository.getContacts();
    }

}
