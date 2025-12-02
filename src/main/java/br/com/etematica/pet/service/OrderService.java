package br.com.etematica.pet.service;

import br.com.etematica.pet.model.OrderItemModel;
import br.com.etematica.pet.model.OrderModel;
import br.com.etematica.pet.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    @Autowired
    OrderRepository orderRepository;

    public Optional<OrderModel> findById(Integer id) {
        return orderRepository.findById(id);
    }

    public List<OrderModel> findAll() {
        return orderRepository.findAll();
    }

    public OrderModel save(OrderModel orderModel) {
        //TODO add price
        return orderRepository.save(orderModel);
    }

    public void deleteById(Integer id) {
        orderRepository.deleteById(id);
    }
}