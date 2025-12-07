package br.com.etematica.pet.mapper;

import br.com.etematica.pet.dto.request.transactionPromotion.TransactionPromotionRequestDTO;
import br.com.etematica.pet.dto.response.transactionPromotion.TransactionPromotionResponseDTO;
import br.com.etematica.pet.model.TransactionPromotionModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TransactionPromotionMapper {

    public TransactionPromotionModel toEntity(TransactionPromotionRequestDTO transactionPromotionRequestDTO) {
        return TransactionPromotionModel.builder()
                .id(transactionPromotionRequestDTO.id())
                .orderId(transactionPromotionRequestDTO.orderId())
                .promotionId(transactionPromotionRequestDTO.promotionId())
                .discountApplied(transactionPromotionRequestDTO.discountApplied())
                .build();
    }

    public TransactionPromotionResponseDTO toResponseDTO(TransactionPromotionModel transactionPromotion) {
        return TransactionPromotionResponseDTO.builder()
                .id(transactionPromotion.getId())
                .orderId(transactionPromotion.getId())
                .promotionId(transactionPromotion.getId())
                .discountApplied(transactionPromotion.getDiscountApplied())
                .build();
    }

    public List<TransactionPromotionResponseDTO> toResponseDTOList(List<TransactionPromotionModel> transactionPromotion) {
        return transactionPromotion.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
