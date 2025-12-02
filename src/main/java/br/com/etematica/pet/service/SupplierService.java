package br.com.etematica.pet.service;

import br.com.etematica.pet.model.SupplierModel;
import br.com.etematica.pet.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {
    @Autowired
    SupplierRepository supplierRepository;

    public Optional<SupplierModel> findById(Integer id) {
        return supplierRepository.findById(id);
    }

    public List<SupplierModel> findAll() {
        return supplierRepository.findAll();
    }

    public SupplierModel save(SupplierModel supplier) {
        return supplierRepository.save(supplier);
    }

    public void deleteById(Integer id) {
        supplierRepository.deleteById(id);
    }

}