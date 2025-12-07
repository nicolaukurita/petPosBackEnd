package br.com.etematica.pet.mapper;

import br.com.etematica.pet.dto.request.salesOrder.SalesOrderRequestDTO;
import br.com.etematica.pet.dto.response.salesOrder.SalesOrderResponseDTO;
import br.com.etematica.pet.model.SalesOrderModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SalesOrderMapper {

    public SalesOrderModel toEntity(SalesOrderRequestDTO salesOrderRequestDTO) {
        return SalesOrderModel.builder()
                .id(salesOrderRequestDTO.id())
                .customerId(salesOrderRequestDTO.customerId())
                .date(salesOrderRequestDTO.date())
                .orderStatus(salesOrderRequestDTO.orderStatus())
                .totalAmount(salesOrderRequestDTO.totalAmount())
                .paymentMethod(salesOrderRequestDTO.paymentMethod())
                .build();
    }

    public SalesOrderResponseDTO toResponseDTO(SalesOrderModel salesOrder) {
        return SalesOrderResponseDTO.builder()
                .id(salesOrder.getId())
                .customerId(salesOrder.getCustomerId())
                .date(salesOrder.getDate())
                .orderStatus(salesOrder.getOrderStatus())
                .totalAmount(salesOrder.getTotalAmount())
                .paymentMethod(salesOrder.getPaymentMethod())
                .build();
    }

    public List<SalesOrderResponseDTO> toResponseDTOList(List<SalesOrderModel> salesOrder) {
        return salesOrder.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
