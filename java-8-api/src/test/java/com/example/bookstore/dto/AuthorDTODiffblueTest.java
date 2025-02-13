package com.example.bookstore.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class AuthorDTODiffblueTest {
  /**
   * Test getters and setters.
   * <p>
   * Methods under test:
   * <ul>
   *   <li>default or parameterless constructor of {@link AuthorDTO}
   *   <li>{@link AuthorDTO#setBooks(List)}
   *   <li>{@link AuthorDTO#setCreatedAt(LocalDateTime)}
   *   <li>{@link AuthorDTO#setEmail(String)}
   *   <li>{@link AuthorDTO#setId(Long)}
   *   <li>{@link AuthorDTO#setName(String)}
   *   <li>{@link AuthorDTO#getBooks()}
   *   <li>{@link AuthorDTO#getCreatedAt()}
   *   <li>{@link AuthorDTO#getEmail()}
   *   <li>{@link AuthorDTO#getId()}
   *   <li>{@link AuthorDTO#getName()}
   * </ul>
   */
  @Test
  @DisplayName("Test getters and setters")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"void com.example.bookstore.dto.AuthorDTO.<init>()",
      "java.util.List com.example.bookstore.dto.AuthorDTO.getBooks()",
      "java.time.LocalDateTime com.example.bookstore.dto.AuthorDTO.getCreatedAt()",
      "java.lang.String com.example.bookstore.dto.AuthorDTO.getEmail()",
      "java.lang.Long com.example.bookstore.dto.AuthorDTO.getId()",
      "java.lang.String com.example.bookstore.dto.AuthorDTO.getName()",
      "void com.example.bookstore.dto.AuthorDTO.setBooks(java.util.List)",
      "void com.example.bookstore.dto.AuthorDTO.setCreatedAt(java.time.LocalDateTime)",
      "void com.example.bookstore.dto.AuthorDTO.setEmail(java.lang.String)",
      "void com.example.bookstore.dto.AuthorDTO.setId(java.lang.Long)",
      "void com.example.bookstore.dto.AuthorDTO.setName(java.lang.String)"})
  void testGettersAndSetters() {
    // Arrange and Act
    AuthorDTO actualAuthorDTO = new AuthorDTO();
    ArrayList<BookDTO> books = new ArrayList<>();
    actualAuthorDTO.setBooks(books);
    LocalDateTime createdAt = LocalDate.of(1970, 1, 1).atStartOfDay();
    actualAuthorDTO.setCreatedAt(createdAt);
    actualAuthorDTO.setEmail("jane.doe@example.org");
    actualAuthorDTO.setId(1L);
    actualAuthorDTO.setName("Name");
    List<BookDTO> actualBooks = actualAuthorDTO.getBooks();
    LocalDateTime actualCreatedAt = actualAuthorDTO.getCreatedAt();
    String actualEmail = actualAuthorDTO.getEmail();
    Long actualId = actualAuthorDTO.getId();

    // Assert
    assertEquals("Name", actualAuthorDTO.getName());
    assertEquals("jane.doe@example.org", actualEmail);
    assertEquals(1L, actualId.longValue());
    assertTrue(actualBooks.isEmpty());
    assertSame(books, actualBooks);
    assertSame(createdAt, actualCreatedAt);
  }
}
