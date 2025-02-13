package com.example.bookstore.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class BookDiffblueTest {
  /**
   * Test getters and setters.
   * <p>
   * Methods under test:
   * <ul>
   *   <li>default or parameterless constructor of {@link Book}
   *   <li>{@link Book#setAuthor(Author)}
   *   <li>{@link Book#setCreatedAt(LocalDateTime)}
   *   <li>{@link Book#setId(Long)}
   *   <li>{@link Book#setIsbn(String)}
   *   <li>{@link Book#setPublicationYear(Integer)}
   *   <li>{@link Book#setTitle(String)}
   *   <li>{@link Book#getAuthor()}
   *   <li>{@link Book#getCreatedAt()}
   *   <li>{@link Book#getId()}
   *   <li>{@link Book#getIsbn()}
   *   <li>{@link Book#getPublicationYear()}
   *   <li>{@link Book#getTitle()}
   * </ul>
   */
  @Test
  @DisplayName("Test getters and setters")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"void com.example.bookstore.model.Book.<init>()",
      "com.example.bookstore.model.Author com.example.bookstore.model.Book.getAuthor()",
      "java.time.LocalDateTime com.example.bookstore.model.Book.getCreatedAt()",
      "java.lang.Long com.example.bookstore.model.Book.getId()",
      "java.lang.String com.example.bookstore.model.Book.getIsbn()",
      "java.lang.Integer com.example.bookstore.model.Book.getPublicationYear()",
      "java.lang.String com.example.bookstore.model.Book.getTitle()",
      "void com.example.bookstore.model.Book.setAuthor(com.example.bookstore.model.Author)",
      "void com.example.bookstore.model.Book.setCreatedAt(java.time.LocalDateTime)",
      "void com.example.bookstore.model.Book.setId(java.lang.Long)",
      "void com.example.bookstore.model.Book.setIsbn(java.lang.String)",
      "void com.example.bookstore.model.Book.setPublicationYear(java.lang.Integer)",
      "void com.example.bookstore.model.Book.setTitle(java.lang.String)"})
  void testGettersAndSetters() {
    // Arrange and Act
    Book actualBook = new Book();
    Author author = new Author();
    author.setBooks(new ArrayList<>());
    author.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author.setEmail("jane.doe@example.org");
    author.setId(1L);
    author.setName("Name");
    actualBook.setAuthor(author);
    LocalDateTime createdAt = LocalDate.of(1970, 1, 1).atStartOfDay();
    actualBook.setCreatedAt(createdAt);
    actualBook.setId(1L);
    actualBook.setIsbn("Isbn");
    actualBook.setPublicationYear(1);
    actualBook.setTitle("Dr");
    Author actualAuthor = actualBook.getAuthor();
    LocalDateTime actualCreatedAt = actualBook.getCreatedAt();
    Long actualId = actualBook.getId();
    String actualIsbn = actualBook.getIsbn();
    Integer actualPublicationYear = actualBook.getPublicationYear();

    // Assert
    assertEquals("Dr", actualBook.getTitle());
    assertEquals("Isbn", actualIsbn);
    assertEquals(1, actualPublicationYear.intValue());
    assertEquals(1L, actualId.longValue());
    assertSame(author, actualAuthor);
    assertSame(createdAt, actualCreatedAt);
  }
}
