package br.com.etematica.pet.service;

import br.com.etematica.pet.model.TransactionPromotionModel;
import br.com.etematica.pet.repository.TransactionPromotionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionPromotionService {
    @Autowired
    TransactionPromotionRepository transactionPromotionRepository;

    public Optional<TransactionPromotionModel> findById(Integer id) {
        return transactionPromotionRepository.findById(id);
    }

    public List<TransactionPromotionModel> findAll() {
        return transactionPromotionRepository.findAll();
    }

    public TransactionPromotionModel save(TransactionPromotionModel transactionPromotion) {
        return transactionPromotionRepository.save(transactionPromotion);
    }

    public void deleteById(Integer id) {
        transactionPromotionRepository.deleteById(id);
    }

}