package com.example.library.service;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.jsoup.Jsoup;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExternalDataService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;


    public ExternalDataService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    // 1. JSON API: OpenLibrary
    public void fetchJsonExample(String query) throws IOException {
        String url = "https://openlibrary.org/search.json?q=" +
                URLEncoder.encode(query, StandardCharsets.UTF_8);

        JsonNode root = new ObjectMapper().readTree(new java.net.URL(url));
        JsonNode docs = root.get("docs");

        if (docs != null && docs.isArray()) {
            for (JsonNode node : docs) {
                if (!node.has("title")) continue;

                String title = node.get("title").asText();

                Book book = new Book();
                book.setTitle(title);

                if (node.has("isbn") && node.get("isbn").isArray() && node.get("isbn").size() > 0) {
                    book.setIsbn(node.get("isbn").get(0).asText());
                }

                List<Author> authors = new ArrayList<>();

                if (node.has("author_name")) {
                    for (JsonNode authorNode : node.get("author_name")) {
                        String name = authorNode.asText();

                        Author author = authorRepository.findAll().stream()
                                .filter(a -> a.getName().equals(name))
                                .findFirst()
                                .orElseGet(() -> authorRepository.save(new Author(null, name, new ArrayList<>())));

                        authors.add(author);
                    }
                }

                book.setAuthors(authors);
                bookRepository.save(book);
            }
        }
    }

    // 2. HTML парсер: Goodreads (приклад категорії "programming")
    public void fetchHtmlExample() throws IOException {
        String url = "https://www.goodreads.com/shelf/show/programming";
        var doc = Jsoup.connect(url).userAgent("Mozilla/5.0").get();
        // Заголовки книг на сторінці
        doc.select("div.leftContainer div.bookTitle").forEach(element -> {
            Book book = new Book();
            book.setTitle(element.text());
            bookRepository.save(book);
        });
    }
}