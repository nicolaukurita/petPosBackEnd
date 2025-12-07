package br.com.etematica.pet.mapper;

import br.com.etematica.pet.dto.request.promotionProducts.PromotionProductRequestDTO;
import br.com.etematica.pet.dto.response.promotionProducts.PromotionProductResponseDTO;
import br.com.etematica.pet.model.PromotionProductModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PromotionProductMapper {

    public PromotionProductModel toEntity(PromotionProductRequestDTO promotionProductsRequestDTO) {
        return PromotionProductModel.builder()
                .id(promotionProductsRequestDTO.id())
                .promotionId(promotionProductsRequestDTO.promotionId())
                .productId(promotionProductsRequestDTO.productId())
                .quantity(promotionProductsRequestDTO.quantity())
                .build();
    }

    public PromotionProductResponseDTO toResponseDTO(PromotionProductModel promotionProducts) {
        return PromotionProductResponseDTO.builder()
                .id(promotionProducts.getId())
                .promotionId(promotionProducts.getId())
                .productId(promotionProducts.getId())
                .quantity(promotionProducts.getQuantity())
                .build();
    }

    public List<PromotionProductResponseDTO> toResponseDTOList(List<PromotionProductModel> promotionProducts) {
        return promotionProducts.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
