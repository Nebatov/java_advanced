package com.example.library.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookFullDTO {
    private Long id;
    private String title;
    private String isbn;
    private List<String> authors;
}