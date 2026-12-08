package com.fifaliana.SpringBoot_CRUD.repository;

import com.fifaliana.SpringBoot_CRUD.modele.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
}
