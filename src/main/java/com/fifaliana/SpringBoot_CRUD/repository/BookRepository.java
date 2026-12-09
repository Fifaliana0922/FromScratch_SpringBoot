package com.fifaliana.SpringBoot_CRUD.repository;

import com.fifaliana.SpringBoot_CRUD.modele.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<BookEntity,Integer> {
}
