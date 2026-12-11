package com.fifaliana.SpringBoot_CRUD.initializer;

import com.fifaliana.SpringBoot_CRUD.modele.Produit;
import com.fifaliana.SpringBoot_CRUD.repository.ProduitRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class ProduitInitializer implements ApplicationRunner {

    private final ProduitRepository produitRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        produitRepository.save(new Produit("Produit 1","Produit voalohany",15));
    }

}
