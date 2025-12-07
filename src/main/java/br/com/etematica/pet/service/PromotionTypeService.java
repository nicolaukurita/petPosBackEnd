package br.com.etematica.pet.service;

import br.com.etematica.pet.model.PromotionTypeModel;
import br.com.etematica.pet.repository.PromotionTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PromotionTypeService {
    @Autowired
    PromotionTypeRepository promotionTypeRepository;

    public Optional<PromotionTypeModel> findById(Integer id) {
        return promotionTypeRepository.findById(id);
    }

    public List<PromotionTypeModel> findAll() {
        return promotionTypeRepository.findAll();
    }

    public PromotionTypeModel save(PromotionTypeModel promotionType) {
        return promotionTypeRepository.save(promotionType);
    }

    public void deleteById(Integer id) {
        promotionTypeRepository.deleteById(id);
    }

}