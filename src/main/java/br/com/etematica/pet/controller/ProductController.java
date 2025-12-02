package br.com.etematica.pet.controller;

import br.com.etematica.pet.dto.request.product.ProductRequestDTO;
import br.com.etematica.pet.dto.response.product.ProductResponseDTO;
import br.com.etematica.pet.mapper.ProductMapper;
import br.com.etematica.pet.model.ProductModel;
import br.com.etematica.pet.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/product")
@CrossOrigin()
public class ProductController {
    @Autowired
    ProductService productService;

    @Autowired
    ProductMapper productMapper;

    @GetMapping
    public Page<ProductResponseDTO> listAll(Pageable pageable) {
        return productMapper.toPageResponseDTOList(productService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> findById(@PathVariable Integer id) {
        Optional<ProductModel> byId = productService.findById(id);
        return byId.map(productModel -> new ResponseEntity<>(productMapper.toResponseDTO(productModel), HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/gtin/{gtin}")
    public ResponseEntity<Page<ProductResponseDTO>> findByGtin(@PathVariable String gtin, Pageable pageable) {
        return new ResponseEntity<>(productMapper.toPageResponseDTOList(productService.findByGtin(gtin, pageable)), HttpStatus.OK);
    }

    @PostMapping
    public ProductResponseDTO addProduct(@Valid @RequestBody ProductRequestDTO productRequestDTO) {
        return productMapper.toResponseDTO(productService.save(productMapper.toEntity(productRequestDTO)));
    }

    @PutMapping("/{id}")
    public ProductResponseDTO updateProduct(@PathVariable Integer id, @Valid @RequestBody ProductRequestDTO productRequestDTO) {
        return productMapper.toResponseDTO(productService.save(productMapper.toEntity(productRequestDTO)));
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Integer id) {
        productService.deleteById(id);
    }
}
