package com.fifaliana.SpringBoot_CRUD.service;

import com.fifaliana.SpringBoot_CRUD.modele.BookEntity;
import com.fifaliana.SpringBoot_CRUD.repository.BookRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BookServiceImplementation implements BookService{

    private final BookRepository bookRepository;

    @Override
    public BookEntity creer(BookEntity bookEntity) {
        return bookRepository.save(bookEntity);
    }

    @Override
    public List<BookEntity> lire() {
        return bookRepository.findAll();
    }

    @Override
    public BookEntity modifier(Integer isbn, BookEntity bookEntity) {
        return bookRepository.findById(isbn)
                .map(b -> {
                    b.setName(bookEntity.getName());
                    b.setCategory(bookEntity.getCategory());
                    b.setAvailable(bookEntity.getAvailable());

                    return bookRepository.save(b);
                }).orElseThrow(()->new RuntimeException("Livre non trouvé"));
    }

    @Override
    public String supprimer(Integer isbn) {
        bookRepository.deleteById(isbn);
        return "Livre supprimer";
    }
}
