package com.fifaliana.SpringBoot_CRUD.service;

import com.fifaliana.SpringBoot_CRUD.modele.BookEntity;

import java.util.List;

public interface BookService {

    BookEntity creer(BookEntity bookEntity);
    List<BookEntity> lire();
    BookEntity modifier(Integer isbn, BookEntity bookEntity);
    String supprimer(Integer isbn);
}
