package br.com.etematica.pet.mapper;

import br.com.etematica.pet.dto.request.orderItem.OrderItemRequestDTO;
import br.com.etematica.pet.dto.response.orderItem.OrderItemResponseDTO;
import br.com.etematica.pet.model.OrderItemModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderItemMapper {

    public OrderItemModel toEntity(OrderItemRequestDTO orderItemRequestDTO) {
        return OrderItemModel.builder()
                .id(orderItemRequestDTO.id())
                .orderId(orderItemRequestDTO.orderId())
                .productId(orderItemRequestDTO.productId())
                .quantity(orderItemRequestDTO.quantity())
                .unitPrice(orderItemRequestDTO.unitPrice())
                .subtotal(orderItemRequestDTO.subtotal())
                .build();
    }

    public OrderItemResponseDTO toResponseDTO(OrderItemModel orderItem) {
        return OrderItemResponseDTO.builder()
                .id(orderItem.getId())
                .orderId(orderItem.getId())
                .productId(orderItem.getId())
                .quantity(orderItem.getQuantity())
                .unitPrice(orderItem.getUnitPrice())
                .subtotal(orderItem.getSubtotal())
                .build();
    }

    public List<OrderItemResponseDTO> toResponseDTOList(List<OrderItemModel> orderItem) {
        return orderItem.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
