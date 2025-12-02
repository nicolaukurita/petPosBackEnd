package br.com.etematica.pet.controller;

import br.com.etematica.pet.dto.request.contact.ContactRequestDTO;
import br.com.etematica.pet.dto.response.contact.ContactResponseDTO;
import br.com.etematica.pet.mapper.ContactMapper;
import br.com.etematica.pet.model.ContactModel;
import br.com.etematica.pet.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/contact")
@CrossOrigin()
public class ContactController {
    @Autowired
    ContactService contactService;

    @Autowired
    ContactMapper contactMapper;

    @GetMapping
    public List<ContactResponseDTO> listAll() {
        return contactMapper.toResponseDTOList(contactService.findAll());
    }

    @GetMapping("/{id}")
    public Optional<ContactResponseDTO> findById(@PathVariable Integer id) {
            Optional<ContactModel> byId = contactService.findById(id);
            return byId.map(contactModel -> contactMapper.toResponseDTO(contactModel));
    }

    @PostMapping
    public ContactResponseDTO addContact(@RequestBody ContactRequestDTO createContactDTO) {
        return contactMapper.toResponseDTO(contactService.save(contactMapper.toEntity(createContactDTO)));
    }

    @PutMapping("/{id}")
    public ContactResponseDTO updateContact(@PathVariable Integer id, @RequestBody ContactRequestDTO createContactDTO) {
        return contactMapper.toResponseDTO(contactService.save(contactMapper.toEntity(createContactDTO)));
    }

    @DeleteMapping("/{id}")
    public void deleteContact(@PathVariable Integer id) {
        contactService.deleteById(id);
    }
}
