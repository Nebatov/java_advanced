package com.example.library.controller;

import com.example.library.service.AuthorService;
import com.example.library.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final AuthorService authorService;
    private final BookService bookService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("authors", authorService.getAllAuthors());
        model.addAttribute("books", bookService.getAllBooks());
        return "index";
    }
}