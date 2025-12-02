package br.com.etematica.pet.controller;

import br.com.etematica.pet.dto.request.purchase.PurchaseRequestDTO;
import br.com.etematica.pet.dto.response.purchase.PurchaseResponseDTO;
import br.com.etematica.pet.mapper.PurchaseMapper;
import br.com.etematica.pet.model.PurchaseModel;
import br.com.etematica.pet.service.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/purchase")
@CrossOrigin()
public class PurchaseController {
    @Autowired
    PurchaseService purchaseService;

    @Autowired
    PurchaseMapper purchaseMapper;

    @GetMapping
    public List<PurchaseResponseDTO> listAll() {
        return purchaseMapper.toResponseDTOList(purchaseService.findAll());
    }

    @GetMapping("/{id}")
    public Optional<PurchaseResponseDTO> findById(@PathVariable Integer id) {
            Optional<PurchaseModel> byId = purchaseService.findById(id);
            return byId.map(purchaseModel -> purchaseMapper.toResponseDTO(purchaseModel));
    }

    @PostMapping
    public PurchaseResponseDTO addPurchase(@RequestBody PurchaseRequestDTO createPurchaseDTO) {
        return purchaseMapper.toResponseDTO(purchaseService.save(purchaseMapper.toEntity(createPurchaseDTO)));
    }

    @PutMapping("/{id}")
    public PurchaseResponseDTO updatePurchase(@PathVariable Integer id, @RequestBody PurchaseRequestDTO createPurchaseDTO) {
        return purchaseMapper.toResponseDTO(purchaseService.save(purchaseMapper.toEntity(createPurchaseDTO)));
    }

    @DeleteMapping("/{id}")
    public void deletePurchase(@PathVariable Integer id) {
        purchaseService.deleteById(id);
    }
}
