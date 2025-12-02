package br.com.etematica.pet.controller;

import br.com.etematica.pet.dto.request.supplier.SupplierRequestDTO;
import br.com.etematica.pet.dto.response.supplier.SupplierResponseDTO;
import br.com.etematica.pet.mapper.SupplierMapper;
import br.com.etematica.pet.model.SupplierModel;
import br.com.etematica.pet.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/supplier")
@CrossOrigin()
public class SupplierController {
    @Autowired
    SupplierService supplierService;

    @Autowired
    SupplierMapper supplierMapper;

    @GetMapping
    public List<SupplierResponseDTO> listAll() {
        return supplierMapper.toResponseDTOList(supplierService.findAll());
    }

    @GetMapping("/{id}")
    public Optional<SupplierResponseDTO> findById(@PathVariable Integer id) {
            Optional<SupplierModel> byId = supplierService.findById(id);
            return byId.map(supplierModel -> supplierMapper.toResponseDTO(supplierModel));
    }

    @PostMapping
    public SupplierResponseDTO addSupplier(@RequestBody SupplierRequestDTO createSupplierDTO) {
        return supplierMapper.toResponseDTO(supplierService.save(supplierMapper.toEntity(createSupplierDTO)));
    }

    @PutMapping("/{id}")
    public SupplierResponseDTO updateSupplier(@PathVariable Integer id, @RequestBody SupplierRequestDTO createSupplierDTO) {
        return supplierMapper.toResponseDTO(supplierService.save(supplierMapper.toEntity(createSupplierDTO)));
    }

    @DeleteMapping("/{id}")
    public void deleteSupplier(@PathVariable Integer id) {
        supplierService.deleteById(id);
    }
}
