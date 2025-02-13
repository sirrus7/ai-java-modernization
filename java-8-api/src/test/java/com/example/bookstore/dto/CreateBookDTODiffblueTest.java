package com.example.bookstore.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class CreateBookDTODiffblueTest {
  /**
   * Test getters and setters.
   * <p>
   * Methods under test:
   * <ul>
   *   <li>default or parameterless constructor of {@link CreateBookDTO}
   *   <li>{@link CreateBookDTO#setAuthorId(Long)}
   *   <li>{@link CreateBookDTO#setIsbn(String)}
   *   <li>{@link CreateBookDTO#setPublicationYear(Integer)}
   *   <li>{@link CreateBookDTO#setTitle(String)}
   *   <li>{@link CreateBookDTO#getAuthorId()}
   *   <li>{@link CreateBookDTO#getIsbn()}
   *   <li>{@link CreateBookDTO#getPublicationYear()}
   *   <li>{@link CreateBookDTO#getTitle()}
   * </ul>
   */
  @Test
  @DisplayName("Test getters and setters")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"void com.example.bookstore.dto.CreateBookDTO.<init>()",
      "java.lang.Long com.example.bookstore.dto.CreateBookDTO.getAuthorId()",
      "java.lang.String com.example.bookstore.dto.CreateBookDTO.getIsbn()",
      "java.lang.Integer com.example.bookstore.dto.CreateBookDTO.getPublicationYear()",
      "java.lang.String com.example.bookstore.dto.CreateBookDTO.getTitle()",
      "void com.example.bookstore.dto.CreateBookDTO.setAuthorId(java.lang.Long)",
      "void com.example.bookstore.dto.CreateBookDTO.setIsbn(java.lang.String)",
      "void com.example.bookstore.dto.CreateBookDTO.setPublicationYear(java.lang.Integer)",
      "void com.example.bookstore.dto.CreateBookDTO.setTitle(java.lang.String)"})
  void testGettersAndSetters() {
    // Arrange and Act
    CreateBookDTO actualCreateBookDTO = new CreateBookDTO();
    actualCreateBookDTO.setAuthorId(1L);
    actualCreateBookDTO.setIsbn("Isbn");
    actualCreateBookDTO.setPublicationYear(1);
    actualCreateBookDTO.setTitle("Dr");
    Long actualAuthorId = actualCreateBookDTO.getAuthorId();
    String actualIsbn = actualCreateBookDTO.getIsbn();
    Integer actualPublicationYear = actualCreateBookDTO.getPublicationYear();

    // Assert
    assertEquals("Dr", actualCreateBookDTO.getTitle());
    assertEquals("Isbn", actualIsbn);
    assertEquals(1, actualPublicationYear.intValue());
    assertEquals(1L, actualAuthorId.longValue());
  }
}
