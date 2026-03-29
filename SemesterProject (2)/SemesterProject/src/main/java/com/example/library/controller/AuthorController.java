package com.example.library.controller;

import com.example.library.dto.AuthorDTO;
import com.example.library.model.Author;
import com.example.library.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @GetMapping
    public List<AuthorDTO> all() {
        return authorService.getAllAuthors();
    }

    @GetMapping("/{id}")
    public AuthorDTO get(@PathVariable Long id) {
        return authorService.getAuthor(id);
    }

    @PostMapping
    public Author create(@RequestBody Author author) {
        return authorService.saveAuthor(author);
    }

    @PutMapping("/{id}")
    public Author update(@PathVariable Long id, @RequestBody Author author) {
        author.setId(id);
        return authorService.saveAuthor(author);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        authorService.deleteAuthor(id);
    }
}