package com.example.bookstore.service;

import com.example.bookstore.dto.AuthorDTO;
import com.example.bookstore.dto.CreateAuthorDTO;
import com.example.bookstore.model.Author;
import com.example.bookstore.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    private AuthorService authorService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        authorService = new AuthorService(authorRepository);
    }

    @Test
    void getAllAuthors_ShouldReturnListOfAuthorDTOs() {
        // Arrange
        Author author1 = new Author();
        author1.setId(1L);
        author1.setName("John Doe");
        author1.setEmail("john@example.com");
        author1.setCreatedAt(LocalDateTime.now());

        Author author2 = new Author();
        author2.setId(2L);
        author2.setName("Jane Smith");
        author2.setEmail("jane@example.com");
        author2.setCreatedAt(LocalDateTime.now());

        when(authorRepository.findAll()).thenReturn(Arrays.asList(author1, author2));

        // Act
        List<AuthorDTO> result = authorService.getAllAuthors();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        
        // Verify DTO conversion for first author
        AuthorDTO firstDto = result.getFirst();
        assertEquals(author1.getId(), firstDto.getId());
        assertEquals(author1.getName(), firstDto.getName());
        assertEquals(author1.getEmail(), firstDto.getEmail());
        assertEquals(author1.getCreatedAt(), firstDto.getCreatedAt());
        
        // Verify DTO conversion for second author
        AuthorDTO secondDto = result.get(1);
        assertEquals(author2.getId(), secondDto.getId());
        assertEquals(author2.getName(), secondDto.getName());
        assertEquals(author2.getEmail(), secondDto.getEmail());
        assertEquals(author2.getCreatedAt(), secondDto.getCreatedAt());
        
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    void createAuthor_ShouldReturnAuthorDTO() {
        // Arrange
        CreateAuthorDTO createDto = new CreateAuthorDTO();
        createDto.setName("New Author");
        createDto.setEmail("new@example.com");

        LocalDateTime now = LocalDateTime.now();
        Author savedAuthor = new Author();
        savedAuthor.setId(1L);
        savedAuthor.setName(createDto.getName());
        savedAuthor.setEmail(createDto.getEmail());
        savedAuthor.setCreatedAt(now);

        when(authorRepository.save(any(Author.class))).thenReturn(savedAuthor);

        // Act
        AuthorDTO result = authorService.createAuthor(createDto);

        // Assert
        assertNotNull(result);
        assertEquals(savedAuthor.getId(), result.getId());
        assertEquals(savedAuthor.getName(), result.getName());
        assertEquals(savedAuthor.getEmail(), result.getEmail());
        assertEquals(savedAuthor.getCreatedAt(), result.getCreatedAt());
        verify(authorRepository, times(1)).save(any(Author.class));
    }
}