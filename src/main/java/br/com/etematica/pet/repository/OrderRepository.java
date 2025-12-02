package br.com.etematica.pet.repository;

import br.com.etematica.pet.model.OrderModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface OrderRepository extends JpaRepository<OrderModel, Integer> {
    Page<OrderModel> findAllByDate(LocalDateTime date, Pageable pageable);

}
