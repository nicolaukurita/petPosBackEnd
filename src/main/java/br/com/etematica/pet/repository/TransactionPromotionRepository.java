package br.com.etematica.pet.repository;

import br.com.etematica.pet.model.TransactionPromotionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionPromotionRepository extends JpaRepository<TransactionPromotionModel, Integer> {
}
