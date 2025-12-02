package br.com.etematica.pet.mapper;

import br.com.etematica.pet.dto.request.purchase.PurchaseRequestDTO;
import br.com.etematica.pet.dto.response.purchase.PurchaseResponseDTO;
import br.com.etematica.pet.model.PurchaseModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PurchaseMapper {

    public PurchaseModel toEntity(PurchaseRequestDTO createPurchaseDTO) {
        return PurchaseModel.builder()
         .id(createPurchaseDTO.id())
         .cnpj(createPurchaseDTO.cnpj())
                .build();
    }


    public PurchaseResponseDTO toResponseDTO(PurchaseModel purchase) {
        return PurchaseResponseDTO.builder()
         .id(purchase.getId())
         .cnpj(purchase.getCnpj())
                .build();
    }

    public List<PurchaseResponseDTO> toResponseDTOList(List<PurchaseModel> purshases) {
        return purshases.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
