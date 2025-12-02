package br.com.etematica.pet.model;

import lombok.*;

import jakarta.persistence.*;

@Entity
@Table(name="supplier")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SupplierModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
}
