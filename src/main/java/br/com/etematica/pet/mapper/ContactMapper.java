package br.com.etematica.pet.mapper;

import br.com.etematica.pet.dto.request.contact.ContactRequestDTO;
import br.com.etematica.pet.dto.response.contact.ContactResponseDTO;
import br.com.etematica.pet.model.ContactModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ContactMapper {

    public ContactModel toEntity(ContactRequestDTO createContactDTO) {
        return ContactModel.builder()
         .id(createContactDTO.id())
         .name(createContactDTO.name())
                .build();
    }


    public ContactResponseDTO toResponseDTO(ContactModel contact) {
        return ContactResponseDTO.builder()
         .id(contact.getId())
         .name(contact.getName())
                .build();
    }

    public List<ContactResponseDTO> toResponseDTOList(List<ContactModel> contacts) {
        return contacts.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
