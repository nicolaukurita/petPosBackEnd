package br.com.etematica.pet.service;

import br.com.etematica.pet.model.SalesOrderModel;
import br.com.etematica.pet.repository.SalesOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalesOrderService {
    @Autowired
    SalesOrderRepository salesOrderRepository;

    public Optional<SalesOrderModel> findById(Integer id) {
        return salesOrderRepository.findById(id);
    }

    public List<SalesOrderModel> findAll() {
        return salesOrderRepository.findAll();
    }

    public SalesOrderModel save(SalesOrderModel salesOrder) {
        return salesOrderRepository.save(salesOrder);
    }

    public void deleteById(Integer id) {
        salesOrderRepository.deleteById(id);
    }

}