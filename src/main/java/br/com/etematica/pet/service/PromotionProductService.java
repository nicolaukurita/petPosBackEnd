package br.com.etematica.pet.service;

import br.com.etematica.pet.model.PromotionProductModel;
import br.com.etematica.pet.repository.PromotionProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PromotionProductService {
    @Autowired
    PromotionProductRepository promotionProductsRepository;

    public Optional<PromotionProductModel> findById(Integer id) {
        return promotionProductsRepository.findById(id);
    }

    public List<PromotionProductModel> findAll() {
        return promotionProductsRepository.findAll();
    }

    public PromotionProductModel save(PromotionProductModel promotionProducts) {
        return promotionProductsRepository.save(promotionProducts);
    }

    public void deleteById(Integer id) {
        promotionProductsRepository.deleteById(id);
    }

}