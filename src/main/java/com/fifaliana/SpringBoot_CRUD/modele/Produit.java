package com.fifaliana.SpringBoot_CRUD.modele;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
@Table(name = "PRODUIT")
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(length = 50)
    public String nom;

    @Column(length = 150)
    public String description;

    public Integer prix;

    public Produit(String nom, String description, Integer prix) {
        this.nom = nom;
        this.description = description;
        this.prix = prix;
    }
}
