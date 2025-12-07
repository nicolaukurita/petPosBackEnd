package br.com.etematica.pet.mapper;

import br.com.etematica.pet.dto.request.promotionType.PromotionTypeRequestDTO;
import br.com.etematica.pet.dto.response.promotionType.PromotionTypeResponseDTO;
import br.com.etematica.pet.model.PromotionTypeModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PromotionTypeMapper {

    public PromotionTypeModel toEntity(PromotionTypeRequestDTO promotionTypeRequestDTO) {
        return PromotionTypeModel.builder()
                .id(promotionTypeRequestDTO.id())
                .typeName(promotionTypeRequestDTO.typeName())
                .build();
    }

    public PromotionTypeResponseDTO toResponseDTO(PromotionTypeModel promotionType) {
        return PromotionTypeResponseDTO.builder()
                .id(promotionType.getId())
                .typeName(promotionType.getTypeName())
                .build();
    }

    public List<PromotionTypeResponseDTO> toResponseDTOList(List<PromotionTypeModel> promotionType) {
        return promotionType.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
