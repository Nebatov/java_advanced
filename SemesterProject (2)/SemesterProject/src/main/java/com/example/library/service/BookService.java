package com.example.library.service;

import com.example.library.dto.BookDTO;
import com.example.library.dto.BookFullDTO;
import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;


    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(b -> new BookDTO(
                        b.getId(),
                        b.getTitle(),
                        b.getIsbn(),
                        b.getAuthors()
                                .stream()
                                .map(Author::getId)
                                .toList()
                ))
                .toList();
    }

    public BookDTO getBook(Long id) {
        return bookRepository.findById(id)
                .map(b -> new BookDTO(
                        b.getId(),
                        b.getTitle(),
                        b.getIsbn(),
                        b.getAuthors()
                                .stream()
                                .map(Author::getId)
                                .toList()
                ))
                .orElse(null);
    }

    public Book saveBook(BookDTO dto) {
        List<Author> authors = authorRepository.findAllById(dto.getAuthorIds());

        Book book = Book.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .isbn(dto.getIsbn())
                .authors(authors)
                .build();

        return bookRepository.save(book);
    }
    public List<BookFullDTO> getAllBooksFull() {
        return bookRepository.findAll()
                .stream()
                .map(b -> new BookFullDTO(
                        b.getId(),
                        b.getTitle(),
                        b.getIsbn(),
                        b.getAuthors()
                                .stream()
                                .map(Author::getName)
                                .toList()
                ))
                .toList();
    }
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}