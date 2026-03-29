package com.example.library.service;

import com.example.library.dto.AuthorDTO;
import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;

    public List<AuthorDTO> getAllAuthors() {
        return authorRepository.findAll()
                .stream()
                .map(a -> new AuthorDTO(
                        a.getId(),
                        a.getName(),
                        a.getBooks()
                                .stream()
                                .map(Book::getId)
                                .toList()
                ))
                .toList();
    }

    public AuthorDTO getAuthor(Long id) {
        return authorRepository.findById(id)
                .map(a -> new AuthorDTO(
                        a.getId(),
                        a.getName(),
                        a.getBooks()
                                .stream()
                                .map(Book::getId)
                                .toList()
                ))
                .orElse(null);
    }

    public Author saveAuthor(Author author) {
        return authorRepository.save(author);
    }

    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }
}