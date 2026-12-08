package com.fifaliana.SpringBoot_CRUD.service;

import com.fifaliana.SpringBoot_CRUD.modele.Produit;
import java.util.List;

public interface ProduitService {

    Produit creer(Produit produit);
    List<Produit> lire();
    Produit modifier(Long id, Produit produit);
    String supprimer(Long id);

}
