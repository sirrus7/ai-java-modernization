package com.example.bookstore.model;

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

class AuthorDiffblueTest {
  /**
   * Test getters and setters.
   * <p>
   * Methods under test:
   * <ul>
   *   <li>default or parameterless constructor of {@link Author}
   *   <li>{@link Author#setBooks(List)}
   *   <li>{@link Author#setCreatedAt(LocalDateTime)}
   *   <li>{@link Author#setEmail(String)}
   *   <li>{@link Author#setId(Long)}
   *   <li>{@link Author#setName(String)}
   *   <li>{@link Author#getBooks()}
   *   <li>{@link Author#getCreatedAt()}
   *   <li>{@link Author#getEmail()}
   *   <li>{@link Author#getId()}
   *   <li>{@link Author#getName()}
   * </ul>
   */
  @Test
  @DisplayName("Test getters and setters")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"void com.example.bookstore.model.Author.<init>()",
      "java.util.List com.example.bookstore.model.Author.getBooks()",
      "java.time.LocalDateTime com.example.bookstore.model.Author.getCreatedAt()",
      "java.lang.String com.example.bookstore.model.Author.getEmail()",
      "java.lang.Long com.example.bookstore.model.Author.getId()",
      "java.lang.String com.example.bookstore.model.Author.getName()",
      "void com.example.bookstore.model.Author.setBooks(java.util.List)",
      "void com.example.bookstore.model.Author.setCreatedAt(java.time.LocalDateTime)",
      "void com.example.bookstore.model.Author.setEmail(java.lang.String)",
      "void com.example.bookstore.model.Author.setId(java.lang.Long)",
      "void com.example.bookstore.model.Author.setName(java.lang.String)"})
  void testGettersAndSetters() {
    // Arrange and Act
    Author actualAuthor = new Author();
    ArrayList<Book> books = new ArrayList<>();
    actualAuthor.setBooks(books);
    LocalDateTime createdAt = LocalDate.of(1970, 1, 1).atStartOfDay();
    actualAuthor.setCreatedAt(createdAt);
    actualAuthor.setEmail("jane.doe@example.org");
    actualAuthor.setId(1L);
    actualAuthor.setName("Name");
    List<Book> actualBooks = actualAuthor.getBooks();
    LocalDateTime actualCreatedAt = actualAuthor.getCreatedAt();
    String actualEmail = actualAuthor.getEmail();
    Long actualId = actualAuthor.getId();

    // Assert
    assertEquals("Name", actualAuthor.getName());
    assertEquals("jane.doe@example.org", actualEmail);
    assertEquals(1L, actualId.longValue());
    assertTrue(actualBooks.isEmpty());
    assertSame(books, actualBooks);
    assertSame(createdAt, actualCreatedAt);
  }
}
