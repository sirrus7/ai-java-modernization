package com.example.bookstore.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class BookDTODiffblueTest {
  /**
   * Test getters and setters.
   * <p>
   * Methods under test:
   * <ul>
   *   <li>default or parameterless constructor of {@link BookDTO}
   *   <li>{@link BookDTO#setAuthorId(Long)}
   *   <li>{@link BookDTO#setCreatedAt(LocalDateTime)}
   *   <li>{@link BookDTO#setId(Long)}
   *   <li>{@link BookDTO#setIsbn(String)}
   *   <li>{@link BookDTO#setPublicationYear(Integer)}
   *   <li>{@link BookDTO#setTitle(String)}
   *   <li>{@link BookDTO#getAuthorId()}
   *   <li>{@link BookDTO#getCreatedAt()}
   *   <li>{@link BookDTO#getId()}
   *   <li>{@link BookDTO#getIsbn()}
   *   <li>{@link BookDTO#getPublicationYear()}
   *   <li>{@link BookDTO#getTitle()}
   * </ul>
   */
  @Test
  @DisplayName("Test getters and setters")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"void com.example.bookstore.dto.BookDTO.<init>()",
      "java.lang.Long com.example.bookstore.dto.BookDTO.getAuthorId()",
      "java.time.LocalDateTime com.example.bookstore.dto.BookDTO.getCreatedAt()",
      "java.lang.Long com.example.bookstore.dto.BookDTO.getId()",
      "java.lang.String com.example.bookstore.dto.BookDTO.getIsbn()",
      "java.lang.Integer com.example.bookstore.dto.BookDTO.getPublicationYear()",
      "java.lang.String com.example.bookstore.dto.BookDTO.getTitle()",
      "void com.example.bookstore.dto.BookDTO.setAuthorId(java.lang.Long)",
      "void com.example.bookstore.dto.BookDTO.setCreatedAt(java.time.LocalDateTime)",
      "void com.example.bookstore.dto.BookDTO.setId(java.lang.Long)",
      "void com.example.bookstore.dto.BookDTO.setIsbn(java.lang.String)",
      "void com.example.bookstore.dto.BookDTO.setPublicationYear(java.lang.Integer)",
      "void com.example.bookstore.dto.BookDTO.setTitle(java.lang.String)"})
  void testGettersAndSetters() {
    // Arrange and Act
    BookDTO actualBookDTO = new BookDTO();
    actualBookDTO.setAuthorId(1L);
    LocalDateTime createdAt = LocalDate.of(1970, 1, 1).atStartOfDay();
    actualBookDTO.setCreatedAt(createdAt);
    actualBookDTO.setId(1L);
    actualBookDTO.setIsbn("Isbn");
    actualBookDTO.setPublicationYear(1);
    actualBookDTO.setTitle("Dr");
    Long actualAuthorId = actualBookDTO.getAuthorId();
    LocalDateTime actualCreatedAt = actualBookDTO.getCreatedAt();
    Long actualId = actualBookDTO.getId();
    String actualIsbn = actualBookDTO.getIsbn();
    Integer actualPublicationYear = actualBookDTO.getPublicationYear();

    // Assert
    assertEquals("Dr", actualBookDTO.getTitle());
    assertEquals("Isbn", actualIsbn);
    assertEquals(1, actualPublicationYear.intValue());
    assertEquals(1L, actualAuthorId.longValue());
    assertEquals(1L, actualId.longValue());
    assertSame(createdAt, actualCreatedAt);
  }
}
