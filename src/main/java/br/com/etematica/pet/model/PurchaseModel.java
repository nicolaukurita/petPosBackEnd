package br.com.etematica.pet.model;

import lombok.*;

import jakarta.persistence.*;

@Entity
@Table(name="purchase")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PurchaseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String cnpj;
}
