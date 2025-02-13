package com.example.bookstore.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.example.bookstore.dto.AuthorDTO;
import com.example.bookstore.dto.CreateAuthorDTO;
import com.example.bookstore.model.Author;
import com.example.bookstore.repository.AuthorRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ContextConfiguration(classes = {AuthorService.class})
@ExtendWith(SpringExtension.class)
class AuthorServiceDiffblueTest {
  @MockBean
  private AuthorRepository authorRepository;

  @Autowired
  private AuthorService authorService;

  /**
   * Test {@link AuthorService#getAllAuthors()}.
   * <ul>
   *   <li>Given {@link Author} (default constructor) Books is {@link ArrayList#ArrayList()}.</li>
   *   <li>Then return size is one.</li>
   * </ul>
   * <p>
   * Method under test: {@link AuthorService#getAllAuthors()}
   */
  @Test
  @DisplayName("Test getAllAuthors(); given Author (default constructor) Books is ArrayList(); then return size is one")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.util.List com.example.bookstore.service.AuthorService.getAllAuthors()"})
  void testGetAllAuthors_givenAuthorBooksIsArrayList_thenReturnSizeIsOne() {
    // Arrange
    Author author = new Author();
    author.setBooks(new ArrayList<>());
    author.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author.setEmail("jane.doe@example.org");
    author.setId(1L);
    author.setName("Name");

    ArrayList<Author> authorList = new ArrayList<>();
    authorList.add(author);
    when(authorRepository.findAll()).thenReturn(authorList);

    // Act
    List<AuthorDTO> actualAllAuthors = authorService.getAllAuthors();

    // Assert
    verify(authorRepository).findAll();
    assertEquals(1, actualAllAuthors.size());
    AuthorDTO getResult = actualAllAuthors.getFirst();
    assertEquals("Name", getResult.getName());
    assertEquals("jane.doe@example.org", getResult.getEmail());
    assertEquals(1L, getResult.getId().longValue());
  }

  /**
   * Test {@link AuthorService#getAllAuthors()}.
   * <ul>
   *   <li>Given {@link Author} (default constructor) Email is {@code john.smith@example.org}.</li>
   *   <li>Then return size is two.</li>
   * </ul>
   * <p>
   * Method under test: {@link AuthorService#getAllAuthors()}
   */
  @Test
  @DisplayName("Test getAllAuthors(); given Author (default constructor) Email is 'john.smith@example.org'; then return size is two")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.util.List com.example.bookstore.service.AuthorService.getAllAuthors()"})
  void testGetAllAuthors_givenAuthorEmailIsJohnSmithExampleOrg_thenReturnSizeIsTwo() {
    // Arrange
    Author author = new Author();
    author.setBooks(new ArrayList<>());
    LocalDate ofResult = LocalDate.of(1970, 1, 1);
    author.setCreatedAt(ofResult.atStartOfDay());
    author.setEmail("jane.doe@example.org");
    author.setId(1L);
    author.setName("Name");

    Author author2 = new Author();
    author2.setBooks(new ArrayList<>());
    author2.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author2.setEmail("john.smith@example.org");
    author2.setId(2L);
    author2.setName("42");

    ArrayList<Author> authorList = new ArrayList<>();
    authorList.add(author2);
    authorList.add(author);
    when(authorRepository.findAll()).thenReturn(authorList);

    // Act
    List<AuthorDTO> actualAllAuthors = authorService.getAllAuthors();

    // Assert
    verify(authorRepository).findAll();
    assertEquals(2, actualAllAuthors.size());
    AuthorDTO getResult = actualAllAuthors.get(1);
    LocalDate toLocalDateResult = getResult.getCreatedAt().toLocalDate();
    assertEquals("1970-01-01", toLocalDateResult.toString());
    AuthorDTO getResult2 = actualAllAuthors.getFirst();
    assertEquals("42", getResult2.getName());
    assertEquals("Name", getResult.getName());
    assertEquals("jane.doe@example.org", getResult.getEmail());
    assertEquals("john.smith@example.org", getResult2.getEmail());
    assertNull(getResult.getBooks());
    assertEquals(1L, getResult.getId().longValue());
    assertEquals(2L, getResult2.getId().longValue());
    assertSame(ofResult, toLocalDateResult);
  }

  /**
   * Test {@link AuthorService#getAllAuthors()}.
   * <ul>
   *   <li>Then return Empty.</li>
   * </ul>
   * <p>
   * Method under test: {@link AuthorService#getAllAuthors()}
   */
  @Test
  @DisplayName("Test getAllAuthors(); then return Empty")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.util.List com.example.bookstore.service.AuthorService.getAllAuthors()"})
  void testGetAllAuthors_thenReturnEmpty() {
    // Arrange
    when(authorRepository.findAll()).thenReturn(new ArrayList<>());

    // Act
    List<AuthorDTO> actualAllAuthors = authorService.getAllAuthors();

    // Assert
    verify(authorRepository).findAll();
    assertTrue(actualAllAuthors.isEmpty());
  }

  /**
   * Test {@link AuthorService#createAuthor(CreateAuthorDTO)}.
   * <p>
   * Method under test: {@link AuthorService#createAuthor(CreateAuthorDTO)}
   */
  @Test
  @DisplayName("Test createAuthor(CreateAuthorDTO)")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({
      "com.example.bookstore.dto.AuthorDTO com.example.bookstore.service.AuthorService.createAuthor(com.example.bookstore.dto.CreateAuthorDTO)"})
  void testCreateAuthor() {
    // Arrange
    Author author = new Author();
    author.setBooks(new ArrayList<>());
    LocalDate ofResult = LocalDate.of(1970, 1, 1);
    author.setCreatedAt(ofResult.atStartOfDay());
    author.setEmail("jane.doe@example.org");
    author.setId(1L);
    author.setName("Name");
    when(authorRepository.save(Mockito.<Author>any())).thenReturn(author);

    CreateAuthorDTO dto = new CreateAuthorDTO();
    dto.setEmail("jane.doe@example.org");
    dto.setName("Name");

    // Act
    AuthorDTO actualCreateAuthorResult = authorService.createAuthor(dto);

    // Assert
    verify(authorRepository).save(isA(Author.class));
    LocalDateTime createdAt = actualCreateAuthorResult.getCreatedAt();
    assertEquals("00:00", createdAt.toLocalTime().toString());
    LocalDate toLocalDateResult = createdAt.toLocalDate();
    assertEquals("1970-01-01", toLocalDateResult.toString());
    assertEquals("Name", actualCreateAuthorResult.getName());
    assertEquals("jane.doe@example.org", actualCreateAuthorResult.getEmail());
    assertNull(actualCreateAuthorResult.getBooks());
    assertEquals(1L, actualCreateAuthorResult.getId().longValue());
    assertSame(ofResult, toLocalDateResult);
  }
}
