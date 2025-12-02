package br.com.etematica.pet.mapper;

import br.com.etematica.pet.dto.request.order.OrderRequestDTO;
import br.com.etematica.pet.dto.response.order.OrderResponseDTO;
import br.com.etematica.pet.model.OrderModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    public OrderModel toEntity(OrderRequestDTO createOrderDTO) {
        return OrderModel.builder()
                .id(createOrderDTO.id())
                .customerId(createOrderDTO.customerId())
                .date(createOrderDTO.date())
                .orderStatus(createOrderDTO.orderStatus())
                .totalAmount(createOrderDTO.totalAmount())
                .paymentMethod(createOrderDTO.paymentMethod())
                .build();
    }

    public OrderResponseDTO toResponseDTO(OrderModel order) {
        return OrderResponseDTO.builder()
                .id(order.getId())
                .customerId(order.getCustomerId())
                .date(order.getDate())
                .orderStatus(order.getOrderStatus())
                .totalAmount(order.getTotalAmount())
                .paymentMethod(order.getPaymentMethod())
                .build();
    }

    public List<OrderResponseDTO> toResponseDTOList(List<OrderModel> orders) {
        return orders.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
