package br.com.etematica.pet.controller;

import br.com.etematica.pet.dto.request.orderItem.OrderItemRequestDTO;
import br.com.etematica.pet.dto.response.orderItem.OrderItemResponseDTO;
import br.com.etematica.pet.mapper.OrderItemMapper;
import br.com.etematica.pet.model.OrderItemModel;
import br.com.etematica.pet.service.OrderItemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/orderItem")
@CrossOrigin()
public class OrderItemController {
    @Autowired
    OrderItemService orderItemService;

    @Autowired
    OrderItemMapper orderItemMapper;

    @GetMapping
    public List<OrderItemResponseDTO> listAll() {
        return orderItemMapper.toResponseDTOList(orderItemService.findAll());
    }

    @GetMapping("/{id}")
    public Optional<OrderItemResponseDTO> findById(@PathVariable Integer id) {
            Optional<OrderItemModel> byId = orderItemService.findById(id);
            return byId.map(orderItemModel -> orderItemMapper.toResponseDTO(orderItemModel));
    }

    @PostMapping
    public OrderItemResponseDTO addOrderItem(@Valid @RequestBody OrderItemRequestDTO createOrderItemDTO) {
        return orderItemMapper.toResponseDTO(orderItemService.save(orderItemMapper.toEntity(createOrderItemDTO)));
    }

    @PutMapping("/{id}")
    public OrderItemResponseDTO updateOrderItem(@Valid @PathVariable Integer id, @RequestBody OrderItemRequestDTO createOrderItemDTO) {
        return orderItemMapper.toResponseDTO(orderItemService.save(orderItemMapper.toEntity(createOrderItemDTO)));
    }

    @DeleteMapping("/{id}")
    public void deleteOrderItem(@PathVariable Integer id) {
        orderItemService.deleteById(id);
    }
}
