package com.example.library.controller;

import com.example.library.dto.BookDTO;
import com.example.library.dto.BookFullDTO;
import com.example.library.model.Book;
import com.example.library.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    public List<BookDTO> all() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public BookDTO get(@PathVariable Long id) {
        return bookService.getBook(id);
    }

    @PostMapping
    public Book create(@RequestBody BookDTO dto) {
        return bookService.saveBook(dto);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody BookDTO dto) {
        dto.setId(id);
        return bookService.saveBook(dto);
    }
    @GetMapping("/full")
    public List<BookFullDTO> getBooksFull() {
        return bookService.getAllBooksFull();
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        bookService.deleteBook(id);
    }
}