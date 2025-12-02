package br.com.etematica.pet.mapper;

import br.com.etematica.pet.dto.request.supplier.SupplierRequestDTO;
import br.com.etematica.pet.dto.response.supplier.SupplierResponseDTO;
import br.com.etematica.pet.model.SupplierModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SupplierMapper {

    public SupplierModel toEntity(SupplierRequestDTO createSupplierDTO) {
        return SupplierModel.builder()
         .id(createSupplierDTO.id())
         .name(createSupplierDTO.name())
                .build();
    }


    public SupplierResponseDTO toResponseDTO(SupplierModel supplier) {
        return SupplierResponseDTO.builder()
         .id(supplier.getId())
         .name(supplier.getName())
                .build();
    }

    public List<SupplierResponseDTO> toResponseDTOList(List<SupplierModel> suppliers) {
        return suppliers.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
