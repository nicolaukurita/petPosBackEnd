package br.com.etematica.pet.repository;

import br.com.etematica.pet.model.ProductModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductModel, Integer> {
    Page<ProductModel> findByGtinContainingOrDescriptionContainingIgnoreCase(String gtin, String description, Pageable pageable);

}
