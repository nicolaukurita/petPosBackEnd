package br.com.etematica.pet.service;

import br.com.etematica.pet.model.PromotionModel;
import br.com.etematica.pet.repository.PromotionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PromotionService {
    @Autowired
    PromotionRepository promotionRepository;

    public Optional<PromotionModel> findById(Integer id) {
        return promotionRepository.findById(id);
    }

    public List<PromotionModel> findAll() {
        return promotionRepository.findAll();
    }

    public PromotionModel save(PromotionModel promotion) {
        return promotionRepository.save(promotion);
    }

    public void deleteById(Integer id) {
        promotionRepository.deleteById(id);
    }

}