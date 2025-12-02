package br.com.etematica.pet.service;

import br.com.etematica.pet.model.ContactModel;
import br.com.etematica.pet.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactService {
    @Autowired
    ContactRepository contactRepository;

    public Optional<ContactModel> findById(Integer id) {
        return contactRepository.findById(id);
    }

    public List<ContactModel> findAll() {
        return contactRepository.findAll();
    }

    public ContactModel save(ContactModel contact) {
        return contactRepository.save(contact);
    }

    public void deleteById(Integer id) {
        contactRepository.deleteById(id);
    }

}