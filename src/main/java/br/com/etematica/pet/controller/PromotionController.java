package br.com.etematica.pet.controller;

import br.com.etematica.pet.dto.request.promotion.PromotionRequestDTO;
import br.com.etematica.pet.dto.response.promotion.PromotionResponseDTO;
import br.com.etematica.pet.mapper.PromotionMapper;
import br.com.etematica.pet.model.PromotionModel;
import br.com.etematica.pet.service.PromotionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/promotion")
@CrossOrigin()
public class PromotionController {
    @Autowired
    PromotionService promotionService;

    @Autowired
    PromotionMapper promotionMapper;

    @GetMapping
    public List<PromotionResponseDTO> listAll() {
        return promotionMapper.toResponseDTOList(promotionService.findAll());
    }

    @GetMapping("/{id}")
    public Optional<PromotionResponseDTO> findById(@PathVariable Integer id) {
            Optional<PromotionModel> byId = promotionService.findById(id);
            return byId.map(promotionModel -> promotionMapper.toResponseDTO(promotionModel));
    }

    @PostMapping
    public PromotionResponseDTO addPromotion(@Valid @RequestBody PromotionRequestDTO createPromotionDTO) {
        return promotionMapper.toResponseDTO(promotionService.save(promotionMapper.toEntity(createPromotionDTO)));
    }

    @PutMapping("/{id}")
    public PromotionResponseDTO updatePromotion(@Valid @PathVariable Integer id, @RequestBody PromotionRequestDTO createPromotionDTO) {
        return promotionMapper.toResponseDTO(promotionService.save(promotionMapper.toEntity(createPromotionDTO)));
    }

    @DeleteMapping("/{id}")
    public void deletePromotion(@PathVariable Integer id) {
        promotionService.deleteById(id);
    }
}
