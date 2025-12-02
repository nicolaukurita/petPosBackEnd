package br.com.etematica.pet.service;

import br.com.etematica.pet.model.OrderItemModel;
import br.com.etematica.pet.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderItemService {
    @Autowired
    OrderItemRepository orderItemRepository;

    public Optional<OrderItemModel> findById(Integer id) {
        return orderItemRepository.findById(id);
    }

    public List<OrderItemModel> findAll() {
        return orderItemRepository.findAll();
    }

    public OrderItemModel save(OrderItemModel orderItem) {
        return orderItemRepository.save(orderItem);
    }

    public void deleteById(Integer id) {
        orderItemRepository.deleteById(id);
    }

}