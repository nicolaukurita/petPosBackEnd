package br.com.etematica.pet.controller;

import br.com.etematica.pet.dto.request.promotionType.PromotionTypeRequestDTO;
import br.com.etematica.pet.dto.response.promotionType.PromotionTypeResponseDTO;
import br.com.etematica.pet.mapper.PromotionTypeMapper;
import br.com.etematica.pet.model.PromotionTypeModel;
import br.com.etematica.pet.service.PromotionTypeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/promotionType")
@CrossOrigin()
public class PromotionTypeController {
    @Autowired
    PromotionTypeService promotionTypeService;

    @Autowired
    PromotionTypeMapper promotionTypeMapper;

    @GetMapping
    public List<PromotionTypeResponseDTO> listAll() {
        return promotionTypeMapper.toResponseDTOList(promotionTypeService.findAll());
    }

    @GetMapping("/{id}")
    public Optional<PromotionTypeResponseDTO> findById(@PathVariable Integer id) {
            Optional<PromotionTypeModel> byId = promotionTypeService.findById(id);
            return byId.map(promotionTypeModel -> promotionTypeMapper.toResponseDTO(promotionTypeModel));
    }

    @PostMapping
    public PromotionTypeResponseDTO addPromotionType(@Valid @RequestBody PromotionTypeRequestDTO createPromotionTypeDTO) {
        return promotionTypeMapper.toResponseDTO(promotionTypeService.save(promotionTypeMapper.toEntity(createPromotionTypeDTO)));
    }

    @PutMapping("/{id}")
    public PromotionTypeResponseDTO updatePromotionType(@Valid @PathVariable Integer id, @RequestBody PromotionTypeRequestDTO createPromotionTypeDTO) {
        return promotionTypeMapper.toResponseDTO(promotionTypeService.save(promotionTypeMapper.toEntity(createPromotionTypeDTO)));
    }

    @DeleteMapping("/{id}")
    public void deletePromotionType(@PathVariable Integer id) {
        promotionTypeService.deleteById(id);
    }
}
