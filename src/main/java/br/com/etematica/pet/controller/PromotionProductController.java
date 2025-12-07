package br.com.etematica.pet.controller;

import br.com.etematica.pet.dto.request.promotionProducts.PromotionProductRequestDTO;
import br.com.etematica.pet.dto.response.promotionProducts.PromotionProductResponseDTO;
import br.com.etematica.pet.mapper.PromotionProductMapper;
import br.com.etematica.pet.model.PromotionProductModel;
import br.com.etematica.pet.service.PromotionProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/promotionProducts")
@CrossOrigin()
public class PromotionProductController {
    @Autowired
    PromotionProductService promotionProductsService;

    @Autowired
    PromotionProductMapper promotionProductsMapper;

    @GetMapping
    public List<PromotionProductResponseDTO> listAll() {
        return promotionProductsMapper.toResponseDTOList(promotionProductsService.findAll());
    }

    @GetMapping("/{id}")
    public Optional<PromotionProductResponseDTO> findById(@PathVariable Integer id) {
            Optional<PromotionProductModel> byId = promotionProductsService.findById(id);
            return byId.map(promotionProductsModel -> promotionProductsMapper.toResponseDTO(promotionProductsModel));
    }

    @PostMapping
    public PromotionProductResponseDTO addPromotionProduct(@Valid @RequestBody PromotionProductRequestDTO createPromotionProductDTO) {
        return promotionProductsMapper.toResponseDTO(promotionProductsService.save(promotionProductsMapper.toEntity(createPromotionProductDTO)));
    }

    @PutMapping("/{id}")
    public PromotionProductResponseDTO updatePromotionProduct(@Valid @PathVariable Integer id, @RequestBody PromotionProductRequestDTO createPromotionProductDTO) {
        return promotionProductsMapper.toResponseDTO(promotionProductsService.save(promotionProductsMapper.toEntity(createPromotionProductDTO)));
    }

    @DeleteMapping("/{id}")
    public void deletePromotionProduct(@PathVariable Integer id) {
        promotionProductsService.deleteById(id);
    }
}
