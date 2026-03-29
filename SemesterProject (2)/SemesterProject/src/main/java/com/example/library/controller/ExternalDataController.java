package com.example.library.controller;

import com.example.library.service.ExternalDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ExternalDataController {

    private final ExternalDataService externalDataService;

    // Завантаження книг через OpenLibrary JSON
    @GetMapping("/api/fetch/json")
    public String fetchJson(@RequestParam(defaultValue = "java") String query) {
        try {
            externalDataService.fetchJsonExample(query);
            return "JSON data fetched successfully for query: " + query;
        } catch (Exception e) {
            e.printStackTrace();
            return "Error fetching JSON data: " + e.getMessage();
        }
    }

    // Завантаження книг через HTML парсер
    @GetMapping("/api/fetch/html")
    public String fetchHtml() {
        try {
            externalDataService.fetchHtmlExample();
            return "HTML data fetched successfully";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error fetching HTML data: " + e.getMessage();
        }
    }
}