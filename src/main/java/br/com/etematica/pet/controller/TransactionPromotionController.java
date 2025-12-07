package br.com.etematica.pet.controller;

import br.com.etematica.pet.dto.request.transactionPromotion.TransactionPromotionRequestDTO;
import br.com.etematica.pet.dto.response.transactionPromotion.TransactionPromotionResponseDTO;
import br.com.etematica.pet.mapper.TransactionPromotionMapper;
import br.com.etematica.pet.model.TransactionPromotionModel;
import br.com.etematica.pet.service.TransactionPromotionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/transactionPromotion")
@CrossOrigin()
public class TransactionPromotionController {
    @Autowired
    TransactionPromotionService transactionPromotionService;

    @Autowired
    TransactionPromotionMapper transactionPromotionMapper;

    @GetMapping
    public List<TransactionPromotionResponseDTO> listAll() {
        return transactionPromotionMapper.toResponseDTOList(transactionPromotionService.findAll());
    }

    @GetMapping("/{id}")
    public Optional<TransactionPromotionResponseDTO> findById(@PathVariable Integer id) {
            Optional<TransactionPromotionModel> byId = transactionPromotionService.findById(id);
            return byId.map(transactionPromotionModel -> transactionPromotionMapper.toResponseDTO(transactionPromotionModel));
    }

    @PostMapping
    public TransactionPromotionResponseDTO addTransactionPromotion(@Valid @RequestBody TransactionPromotionRequestDTO createTransactionPromotionDTO) {
        return transactionPromotionMapper.toResponseDTO(transactionPromotionService.save(transactionPromotionMapper.toEntity(createTransactionPromotionDTO)));
    }

    @PutMapping("/{id}")
    public TransactionPromotionResponseDTO updateTransactionPromotion(@Valid @PathVariable Integer id, @RequestBody TransactionPromotionRequestDTO createTransactionPromotionDTO) {
        return transactionPromotionMapper.toResponseDTO(transactionPromotionService.save(transactionPromotionMapper.toEntity(createTransactionPromotionDTO)));
    }

    @DeleteMapping("/{id}")
    public void deleteTransactionPromotion(@PathVariable Integer id) {
        transactionPromotionService.deleteById(id);
    }
}
