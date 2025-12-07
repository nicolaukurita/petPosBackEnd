package br.com.etematica.pet.mapper;

import br.com.etematica.pet.dto.request.promotion.PromotionRequestDTO;
import br.com.etematica.pet.dto.response.promotion.PromotionResponseDTO;
import br.com.etematica.pet.model.PromotionModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PromotionMapper {

    public PromotionModel toEntity(PromotionRequestDTO promotionRequestDTO) {
        return PromotionModel.builder()
                .id(promotionRequestDTO.id())
                .name(promotionRequestDTO.name())
                .description(promotionRequestDTO.description())
                .startDate(promotionRequestDTO.startDate())
                .endDate(promotionRequestDTO.endDate())
                .isActive(promotionRequestDTO.isActive())
                .promotionTypeId(promotionRequestDTO.promotionTypeId())
                .discountValue(promotionRequestDTO.discountValue())
                .requiresCoupon(promotionRequestDTO.requiresCoupon())
                .build();
    }

    public PromotionResponseDTO toResponseDTO(PromotionModel promotion) {
        return PromotionResponseDTO.builder()
                .id(promotion.getId())
                .name(promotion.getName())
                .description(promotion.getDescription())
                .startDate(promotion.getStartDate())
                .endDate(promotion.getEndDate())
                .isActive(promotion.getIsActive())
                .promotionTypeId(promotion.getId())
                .discountValue(promotion.getDiscountValue())
                .requiresCoupon(promotion.getRequiresCoupon())
                .build();
    }

    public List<PromotionResponseDTO> toResponseDTOList(List<PromotionModel> promotion) {
        return promotion.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
