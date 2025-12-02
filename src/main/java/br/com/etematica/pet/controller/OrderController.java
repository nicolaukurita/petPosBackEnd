package br.com.etematica.pet.controller;

import br.com.etematica.pet.dto.request.order.CartDTO;
import br.com.etematica.pet.dto.request.order.OrderDTO;
import br.com.etematica.pet.dto.response.order.OrderResponseDTO;
import br.com.etematica.pet.mapper.OrderMapper;
import br.com.etematica.pet.model.OrderItemModel;
import br.com.etematica.pet.model.OrderModel;
import br.com.etematica.pet.service.OrderItemService;
import br.com.etematica.pet.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping(value = "/order")
@CrossOrigin()
public class OrderController {
    @Autowired
    OrderService orderService;

    @Autowired
    OrderItemService orderItemService;

    @Autowired
    OrderMapper orderMapper;

    @GetMapping
    public List<OrderResponseDTO> listAll() {
        return orderMapper.toResponseDTOList(orderService.findAll());
    }

    @GetMapping("/{id}")
    public Optional<OrderResponseDTO> findById(@PathVariable Integer id) {
        Optional<OrderModel> byId = orderService.findById(id);
        return byId.map(orderModel -> orderMapper.toResponseDTO(orderModel));
    }

    @PostMapping
    public OrderResponseDTO addOrder(@Valid @RequestBody OrderDTO orderDTO) {
        OrderModel orderModel = OrderModel.builder()
                .date(LocalDateTime.now())
                .orderStatus("Completed")
                .totalAmount(orderDTO.getTotalAmount())
                .paymentMethod(orderDTO.getPaymentMethod())
                .build();
        OrderModel saved = orderService.save(orderModel);
        for (CartDTO cartDTO : orderDTO.getCartDTO()) {
            OrderItemModel orderItemModel = OrderItemModel.builder()
                    .orderId(saved.getId())
                    .productId(cartDTO.getId())
                    .quantity(cartDTO.getQuantity())
                    .unitPrice(cartDTO.getSellPrice())
                    .subtotal(cartDTO.getTotalAmount())
                    .build();
            orderItemService.save(orderItemModel);
        }
        return orderMapper.toResponseDTO(orderModel);
    }

/*    @PutMapping("/{id}")
    public OrderResponseDTO updateOrder(@PathVariable Integer id, @RequestBody OrderRequestDTO orderRequestDTO) {
        return orderMapper.toResponseDTO(orderService.save(orderMapper.toEntity(orderRequestDTO)));
    }*/

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Integer id) {
        orderService.deleteById(id);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleValidationExceptions(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
    }
}
