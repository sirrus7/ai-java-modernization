package com.example.bookstore.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

public class DTOs {
    @Data
    public static class AuthorDTO {
        private Long id;
        private String name;
        private String email;
        private LocalDateTime createdAt;
        private List<BookDTO> books;
    }

    @Data
    public static class CreateAuthorDTO {
        private String name;
        private String email;
    }

    @Data
    public static class BookDTO {
        private Long id;
        private String title;
        private String isbn;
        private Integer publicationYear;
        private Long authorId;
        private LocalDateTime createdAt;
    }

    @Data
    public static class CreateBookDTO {
        private String title;
        private String isbn;
        private Integer publicationYear;
        private Long authorId;
    }
}