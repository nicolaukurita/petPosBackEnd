package br.com.etematica.pet.service;

import br.com.etematica.pet.model.PurchaseModel;
import br.com.etematica.pet.repository.PurchaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseService {
    @Autowired
    PurchaseRepository purchaseRepository;

    public Optional<PurchaseModel> findById(Integer id) {
        return purchaseRepository.findById(id);
    }

    public List<PurchaseModel> findAll() {
        return purchaseRepository.findAll();
    }

    public PurchaseModel save(PurchaseModel purchase) {
        return purchaseRepository.save(purchase);
    }

    public void deleteById(Integer id) {
        purchaseRepository.deleteById(id);
    }

}