package br.com.etematica.pet.repository;

import br.com.etematica.pet.model.SalesOrderModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalesOrderRepository extends JpaRepository<SalesOrderModel, Integer> {
}
