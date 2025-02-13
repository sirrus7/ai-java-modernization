package com.example.bookstore.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class CreateAuthorDTODiffblueTest {
  /**
   * Test getters and setters.
   * <p>
   * Methods under test:
   * <ul>
   *   <li>default or parameterless constructor of {@link CreateAuthorDTO}
   *   <li>{@link CreateAuthorDTO#setEmail(String)}
   *   <li>{@link CreateAuthorDTO#setName(String)}
   *   <li>{@link CreateAuthorDTO#getEmail()}
   *   <li>{@link CreateAuthorDTO#getName()}
   * </ul>
   */
  @Test
  @DisplayName("Test getters and setters")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"void com.example.bookstore.dto.CreateAuthorDTO.<init>()",
      "java.lang.String com.example.bookstore.dto.CreateAuthorDTO.getEmail()",
      "java.lang.String com.example.bookstore.dto.CreateAuthorDTO.getName()",
      "void com.example.bookstore.dto.CreateAuthorDTO.setEmail(java.lang.String)",
      "void com.example.bookstore.dto.CreateAuthorDTO.setName(java.lang.String)"})
  void testGettersAndSetters() {
    // Arrange and Act
    CreateAuthorDTO actualCreateAuthorDTO = new CreateAuthorDTO();
    actualCreateAuthorDTO.setEmail("jane.doe@example.org");
    actualCreateAuthorDTO.setName("Name");
    String actualEmail = actualCreateAuthorDTO.getEmail();

    // Assert
    assertEquals("Name", actualCreateAuthorDTO.getName());
    assertEquals("jane.doe@example.org", actualEmail);
  }
}
