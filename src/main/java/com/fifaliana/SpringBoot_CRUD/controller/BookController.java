package com.fifaliana.SpringBoot_CRUD.controller;

import com.fifaliana.SpringBoot_CRUD.modele.BookEntity;
import com.fifaliana.SpringBoot_CRUD.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
@AllArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping("/create")
    public BookEntity create(@RequestBody BookEntity book){
        return bookService.creer(book);
    }

    @GetMapping("/read")
    public List<BookEntity> read(){
        return bookService.lire();
    }

    @PutMapping("/update/{isbn}")
    public BookEntity update(@PathVariable Integer isbn,@RequestBody BookEntity book){
        return bookService.modifier(isbn, book);
    }

    @DeleteMapping("/delete/{isbn}")
    public String delete(@PathVariable Integer isbn){
        bookService.supprimer(isbn);
        return "Livre supprimé";
    }

}
