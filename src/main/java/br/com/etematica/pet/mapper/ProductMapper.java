package br.com.etematica.pet.mapper;

import br.com.etematica.pet.dto.request.product.ProductRequestDTO;
import br.com.etematica.pet.dto.response.product.ProductResponseDTO;
import br.com.etematica.pet.model.ProductModel;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProductMapper {

    public ProductModel toEntity(ProductRequestDTO createProductDTO) {
        return ProductModel.builder()
                .id(createProductDTO.id())
                .code(createProductDTO.code())
                .gtin(createProductDTO.gtin())
                .description(createProductDTO.description())
                .ncm(createProductDTO.ncm())
                .buyPrice(createProductDTO.buyPrice())
                .sellPrice(createProductDTO.sellPrice())
                .build();
    }


    public ProductResponseDTO toResponseDTO(ProductModel product) {
        return ProductResponseDTO.builder()
                .id(product.getId())
                .gtin(product.getGtin())
                .description(product.getDescription())
                .buyPrice(product.getBuyPrice())
                .sellPrice(product.getSellPrice())
                .build();
    }

    public List<ProductResponseDTO> toResponseDTOList(Page<ProductModel> products) {
        return products.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public Page<ProductResponseDTO> toPageResponseDTOList(Page<ProductModel> products) {
        return products.map(entity -> {
            ProductResponseDTO productResponseDTO = new ProductResponseDTO();
            // Manually copy properties from entity to productResponseDTO
            productResponseDTO.setId(entity.getId());
            productResponseDTO.setDescription(entity.getDescription());
            productResponseDTO.setGtin(entity.getGtin());
            productResponseDTO.setBuyPrice(entity.getBuyPrice());
            productResponseDTO.setSellPrice(entity.getSellPrice());
            // ... other properties
            return productResponseDTO;
        });
    }

}
