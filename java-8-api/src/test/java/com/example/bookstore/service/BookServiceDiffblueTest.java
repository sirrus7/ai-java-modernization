package com.example.bookstore.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.example.bookstore.dto.BookDTO;
import com.example.bookstore.dto.CreateBookDTO;
import com.example.bookstore.model.Author;
import com.example.bookstore.model.Book;
import com.example.bookstore.repository.AuthorRepository;
import com.example.bookstore.repository.BookRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.persistence.EntityNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ContextConfiguration(classes = {BookService.class})
@ExtendWith(SpringExtension.class)
class BookServiceDiffblueTest {
  @MockBean
  private AuthorRepository authorRepository;

  @MockBean
  private BookRepository bookRepository;

  @Autowired
  private BookService bookService;

  /**
   * Test {@link BookService#getAllBooks()}.
   * <p>
   * Method under test: {@link BookService#getAllBooks()}
   */
  @Test
  @DisplayName("Test getAllBooks()")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.util.List com.example.bookstore.service.BookService.getAllBooks()"})
  void testGetAllBooks() {
    // Arrange
    when(bookRepository.findAll()).thenThrow(new EntityNotFoundException("An error occurred"));

    // Act and Assert
    assertThrows(EntityNotFoundException.class, () -> bookService.getAllBooks());
    verify(bookRepository).findAll();
  }

  /**
   * Test {@link BookService#getAllBooks()}.
   * <ul>
   *   <li>Given {@link Author} (default constructor) Email is {@code john.smith@example.org}.</li>
   *   <li>Then return size is two.</li>
   * </ul>
   * <p>
   * Method under test: {@link BookService#getAllBooks()}
   */
  @Test
  @DisplayName("Test getAllBooks(); given Author (default constructor) Email is 'john.smith@example.org'; then return size is two")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.util.List com.example.bookstore.service.BookService.getAllBooks()"})
  void testGetAllBooks_givenAuthorEmailIsJohnSmithExampleOrg_thenReturnSizeIsTwo() {
    // Arrange
    Author author = new Author();
    author.setBooks(new ArrayList<>());
    author.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author.setEmail("jane.doe@example.org");
    author.setId(1L);
    author.setName("Name");

    Book book = new Book();
    book.setAuthor(author);
    book.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    book.setId(1L);
    book.setIsbn("Isbn");
    book.setPublicationYear(1);
    book.setTitle("Dr");

    Author author2 = new Author();
    author2.setBooks(new ArrayList<>());
    author2.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author2.setEmail("john.smith@example.org");
    author2.setId(2L);
    author2.setName("42");

    Book book2 = new Book();
    book2.setAuthor(author2);
    book2.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    book2.setId(2L);
    book2.setIsbn("42");
    book2.setPublicationYear(0);
    book2.setTitle("Mr");

    ArrayList<Book> bookList = new ArrayList<>();
    bookList.add(book2);
    bookList.add(book);
    when(bookRepository.findAll()).thenReturn(bookList);

    // Act
    List<BookDTO> actualAllBooks = bookService.getAllBooks();

    // Assert
    verify(bookRepository).findAll();
    assertEquals(2, actualAllBooks.size());
    BookDTO getResult = actualAllBooks.getFirst();
    assertEquals("42", getResult.getIsbn());
    BookDTO getResult2 = actualAllBooks.get(1);
    assertEquals("Dr", getResult2.getTitle());
    assertEquals("Isbn", getResult2.getIsbn());
    assertEquals("Mr", getResult.getTitle());
    assertEquals(0, getResult.getPublicationYear().intValue());
    assertEquals(1, getResult2.getPublicationYear().intValue());
    assertEquals(1L, getResult2.getAuthorId().longValue());
    assertEquals(1L, getResult2.getId().longValue());
    assertEquals(2L, getResult.getAuthorId().longValue());
    assertEquals(2L, getResult.getId().longValue());
  }

  /**
   * Test {@link BookService#getAllBooks()}.
   * <ul>
   *   <li>Given {@link Book} (default constructor) Author is {@link Author} (default constructor).</li>
   *   <li>Then return size is one.</li>
   * </ul>
   * <p>
   * Method under test: {@link BookService#getAllBooks()}
   */
  @Test
  @DisplayName("Test getAllBooks(); given Book (default constructor) Author is Author (default constructor); then return size is one")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.util.List com.example.bookstore.service.BookService.getAllBooks()"})
  void testGetAllBooks_givenBookAuthorIsAuthor_thenReturnSizeIsOne() {
    // Arrange
    Author author = new Author();
    author.setBooks(new ArrayList<>());
    author.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author.setEmail("jane.doe@example.org");
    author.setId(1L);
    author.setName("Name");

    Book book = new Book();
    book.setAuthor(author);
    book.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    book.setId(1L);
    book.setIsbn("Isbn");
    book.setPublicationYear(1);
    book.setTitle("Dr");

    ArrayList<Book> bookList = new ArrayList<>();
    bookList.add(book);
    when(bookRepository.findAll()).thenReturn(bookList);

    // Act
    List<BookDTO> actualAllBooks = bookService.getAllBooks();

    // Assert
    verify(bookRepository).findAll();
    assertEquals(1, actualAllBooks.size());
    BookDTO getResult = actualAllBooks.getFirst();
    assertEquals("Dr", getResult.getTitle());
    assertEquals("Isbn", getResult.getIsbn());
    assertEquals(1, getResult.getPublicationYear().intValue());
    assertEquals(1L, getResult.getAuthorId().longValue());
    assertEquals(1L, getResult.getId().longValue());
  }

  /**
   * Test {@link BookService#getAllBooks()}.
   * <ul>
   *   <li>Given {@link BookRepository} {@link JpaRepository#findAll()} return {@link ArrayList#ArrayList()}.</li>
   *   <li>Then return Empty.</li>
   * </ul>
   * <p>
   * Method under test: {@link BookService#getAllBooks()}
   */
  @Test
  @DisplayName("Test getAllBooks(); given BookRepository findAll() return ArrayList(); then return Empty")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.util.List com.example.bookstore.service.BookService.getAllBooks()"})
  void testGetAllBooks_givenBookRepositoryFindAllReturnArrayList_thenReturnEmpty() {
    // Arrange
    when(bookRepository.findAll()).thenReturn(new ArrayList<>());

    // Act
    List<BookDTO> actualAllBooks = bookService.getAllBooks();

    // Assert
    verify(bookRepository).findAll();
    assertTrue(actualAllBooks.isEmpty());
  }

  /**
   * Test {@link BookService#getAllBooks()}.
   * <ul>
   *   <li>Then calls {@link Book#getAuthor()}.</li>
   * </ul>
   * <p>
   * Method under test: {@link BookService#getAllBooks()}
   */
  @Test
  @DisplayName("Test getAllBooks(); then calls getAuthor()")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.util.List com.example.bookstore.service.BookService.getAllBooks()"})
  void testGetAllBooks_thenCallsGetAuthor() {
    // Arrange
    Author author = new Author();
    author.setBooks(new ArrayList<>());
    author.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author.setEmail("jane.doe@example.org");
    author.setId(1L);
    author.setName("Name");

    Author author2 = new Author();
    author2.setBooks(new ArrayList<>());
    author2.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author2.setEmail("jane.doe@example.org");
    author2.setId(1L);
    author2.setName("Name");
    Book book = mock(Book.class);
    when(book.getCreatedAt()).thenThrow(new EntityNotFoundException("An error occurred"));
    when(book.getAuthor()).thenReturn(author2);
    when(book.getPublicationYear()).thenReturn(1);
    when(book.getId()).thenReturn(1L);
    when(book.getIsbn()).thenReturn("Isbn");
    when(book.getTitle()).thenReturn("Dr");
    doNothing().when(book).setAuthor(Mockito.<Author>any());
    doNothing().when(book).setCreatedAt(Mockito.<LocalDateTime>any());
    doNothing().when(book).setId(Mockito.<Long>any());
    doNothing().when(book).setIsbn(Mockito.<String>any());
    doNothing().when(book).setPublicationYear(Mockito.<Integer>any());
    doNothing().when(book).setTitle(Mockito.<String>any());
    book.setAuthor(author);
    book.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    book.setId(1L);
    book.setIsbn("Isbn");
    book.setPublicationYear(1);
    book.setTitle("Dr");

    ArrayList<Book> bookList = new ArrayList<>();
    bookList.add(book);
    when(bookRepository.findAll()).thenReturn(bookList);

    // Act and Assert
    assertThrows(EntityNotFoundException.class, () -> bookService.getAllBooks());
    verify(book).getAuthor();
    verify(book).getCreatedAt();
    verify(book).getId();
    verify(book).getIsbn();
    verify(book).getPublicationYear();
    verify(book).getTitle();
    verify(book).setAuthor(isA(Author.class));
    verify(book).setCreatedAt(isA(LocalDateTime.class));
    verify(book).setId(eq(1L));
    verify(book).setIsbn(eq("Isbn"));
    verify(book).setPublicationYear(eq(1));
    verify(book).setTitle(eq("Dr"));
    verify(bookRepository).findAll();
  }

  /**
   * Test {@link BookService#createBook(CreateBookDTO)}.
   * <p>
   * Method under test: {@link BookService#createBook(CreateBookDTO)}
   */
  @Test
  @DisplayName("Test createBook(CreateBookDTO)")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({
      "com.example.bookstore.dto.BookDTO com.example.bookstore.service.BookService.createBook(com.example.bookstore.dto.CreateBookDTO)"})
  void testCreateBook() {
    // Arrange
    when(bookRepository.save(Mockito.<Book>any())).thenThrow(new EntityNotFoundException("An error occurred"));

    Author author = new Author();
    author.setBooks(new ArrayList<>());
    author.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author.setEmail("jane.doe@example.org");
    author.setId(1L);
    author.setName("Name");
    Optional<Author> ofResult = Optional.of(author);
    when(authorRepository.findById(Mockito.<Long>any())).thenReturn(ofResult);

    CreateBookDTO dto = new CreateBookDTO();
    dto.setAuthorId(1L);
    dto.setIsbn("Isbn");
    dto.setPublicationYear(1);
    dto.setTitle("Dr");

    // Act and Assert
    assertThrows(EntityNotFoundException.class, () -> bookService.createBook(dto));
    verify(authorRepository).findById(eq(1L));
    verify(bookRepository).save(isA(Book.class));
  }

  /**
   * Test {@link BookService#createBook(CreateBookDTO)}.
   * <ul>
   *   <li>Given {@link AuthorRepository} {@link CrudRepository#findById(Object)} return empty.</li>
   *   <li>Then calls {@link Book#setAuthor(Author)}.</li>
   * </ul>
   * <p>
   * Method under test: {@link BookService#createBook(CreateBookDTO)}
   */
  @Test
  @DisplayName("Test createBook(CreateBookDTO); given AuthorRepository findById(Object) return empty; then calls setAuthor(Author)")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({
      "com.example.bookstore.dto.BookDTO com.example.bookstore.service.BookService.createBook(com.example.bookstore.dto.CreateBookDTO)"})
  void testCreateBook_givenAuthorRepositoryFindByIdReturnEmpty_thenCallsSetAuthor() {
    // Arrange
    Author author = new Author();
    author.setBooks(new ArrayList<>());
    author.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author.setEmail("jane.doe@example.org");
    author.setId(1L);
    author.setName("Name");
    Book book = mock(Book.class);
    doNothing().when(book).setAuthor(Mockito.<Author>any());
    doNothing().when(book).setCreatedAt(Mockito.<LocalDateTime>any());
    doNothing().when(book).setId(Mockito.<Long>any());
    doNothing().when(book).setIsbn(Mockito.<String>any());
    doNothing().when(book).setPublicationYear(Mockito.<Integer>any());
    doNothing().when(book).setTitle(Mockito.<String>any());
    book.setAuthor(author);
    book.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    book.setId(1L);
    book.setIsbn("Isbn");
    book.setPublicationYear(1);
    book.setTitle("Dr");
    Optional<Author> emptyResult = Optional.empty();
    when(authorRepository.findById(Mockito.<Long>any())).thenReturn(emptyResult);

    CreateBookDTO dto = new CreateBookDTO();
    dto.setAuthorId(1L);
    dto.setIsbn("Isbn");
    dto.setPublicationYear(1);
    dto.setTitle("Dr");

    // Act and Assert
    assertThrows(EntityNotFoundException.class, () -> bookService.createBook(dto));
    verify(book).setAuthor(isA(Author.class));
    verify(book).setCreatedAt(isA(LocalDateTime.class));
    verify(book).setId(eq(1L));
    verify(book).setIsbn(eq("Isbn"));
    verify(book).setPublicationYear(eq(1));
    verify(book).setTitle(eq("Dr"));
    verify(authorRepository).findById(eq(1L));
  }

  /**
   * Test {@link BookService#createBook(CreateBookDTO)}.
   * <ul>
   *   <li>Then calls {@link Book#getAuthor()}.</li>
   * </ul>
   * <p>
   * Method under test: {@link BookService#createBook(CreateBookDTO)}
   */
  @Test
  @DisplayName("Test createBook(CreateBookDTO); then calls getAuthor()")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({
      "com.example.bookstore.dto.BookDTO com.example.bookstore.service.BookService.createBook(com.example.bookstore.dto.CreateBookDTO)"})
  void testCreateBook_thenCallsGetAuthor() {
    // Arrange
    Author author = new Author();
    author.setBooks(new ArrayList<>());
    author.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author.setEmail("jane.doe@example.org");
    author.setId(1L);
    author.setName("Name");

    Author author2 = new Author();
    author2.setBooks(new ArrayList<>());
    author2.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author2.setEmail("jane.doe@example.org");
    author2.setId(1L);
    author2.setName("Name");
    Book book = mock(Book.class);
    when(book.getCreatedAt()).thenThrow(new EntityNotFoundException("An error occurred"));
    when(book.getAuthor()).thenReturn(author2);
    when(book.getPublicationYear()).thenReturn(1);
    when(book.getId()).thenReturn(1L);
    when(book.getIsbn()).thenReturn("Isbn");
    when(book.getTitle()).thenReturn("Dr");
    doNothing().when(book).setAuthor(Mockito.<Author>any());
    doNothing().when(book).setCreatedAt(Mockito.<LocalDateTime>any());
    doNothing().when(book).setId(Mockito.<Long>any());
    doNothing().when(book).setIsbn(Mockito.<String>any());
    doNothing().when(book).setPublicationYear(Mockito.<Integer>any());
    doNothing().when(book).setTitle(Mockito.<String>any());
    book.setAuthor(author);
    book.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    book.setId(1L);
    book.setIsbn("Isbn");
    book.setPublicationYear(1);
    book.setTitle("Dr");
    when(bookRepository.save(Mockito.<Book>any())).thenReturn(book);

    Author author3 = new Author();
    author3.setBooks(new ArrayList<>());
    author3.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author3.setEmail("jane.doe@example.org");
    author3.setId(1L);
    author3.setName("Name");
    Optional<Author> ofResult = Optional.of(author3);
    when(authorRepository.findById(Mockito.<Long>any())).thenReturn(ofResult);

    CreateBookDTO dto = new CreateBookDTO();
    dto.setAuthorId(1L);
    dto.setIsbn("Isbn");
    dto.setPublicationYear(1);
    dto.setTitle("Dr");

    // Act and Assert
    assertThrows(EntityNotFoundException.class, () -> bookService.createBook(dto));
    verify(book).getAuthor();
    verify(book).getCreatedAt();
    verify(book).getId();
    verify(book).getIsbn();
    verify(book).getPublicationYear();
    verify(book).getTitle();
    verify(book).setAuthor(isA(Author.class));
    verify(book).setCreatedAt(isA(LocalDateTime.class));
    verify(book).setId(eq(1L));
    verify(book).setIsbn(eq("Isbn"));
    verify(book).setPublicationYear(eq(1));
    verify(book).setTitle(eq("Dr"));
    verify(authorRepository).findById(eq(1L));
    verify(bookRepository).save(isA(Book.class));
  }

  /**
   * Test {@link BookService#createBook(CreateBookDTO)}.
   * <ul>
   *   <li>Then return CreatedAt toLocalTime toString is {@code 00:00}.</li>
   * </ul>
   * <p>
   * Method under test: {@link BookService#createBook(CreateBookDTO)}
   */
  @Test
  @DisplayName("Test createBook(CreateBookDTO); then return CreatedAt toLocalTime toString is '00:00'")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({
      "com.example.bookstore.dto.BookDTO com.example.bookstore.service.BookService.createBook(com.example.bookstore.dto.CreateBookDTO)"})
  void testCreateBook_thenReturnCreatedAtToLocalTimeToStringIs0000() {
    // Arrange
    Author author = new Author();
    author.setBooks(new ArrayList<>());
    author.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author.setEmail("jane.doe@example.org");
    author.setId(1L);
    author.setName("Name");

    Book book = new Book();
    book.setAuthor(author);
    LocalDate ofResult = LocalDate.of(1970, 1, 1);
    book.setCreatedAt(ofResult.atStartOfDay());
    book.setId(1L);
    book.setIsbn("Isbn");
    book.setPublicationYear(1);
    book.setTitle("Dr");
    when(bookRepository.save(Mockito.<Book>any())).thenReturn(book);

    Author author2 = new Author();
    author2.setBooks(new ArrayList<>());
    author2.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    author2.setEmail("jane.doe@example.org");
    author2.setId(1L);
    author2.setName("Name");
    Optional<Author> ofResult2 = Optional.of(author2);
    when(authorRepository.findById(Mockito.<Long>any())).thenReturn(ofResult2);

    CreateBookDTO dto = new CreateBookDTO();
    dto.setAuthorId(1L);
    dto.setIsbn("Isbn");
    dto.setPublicationYear(1);
    dto.setTitle("Dr");

    // Act
    BookDTO actualCreateBookResult = bookService.createBook(dto);

    // Assert
    verify(authorRepository).findById(eq(1L));
    verify(bookRepository).save(isA(Book.class));
    LocalDateTime createdAt = actualCreateBookResult.getCreatedAt();
    assertEquals("00:00", createdAt.toLocalTime().toString());
    LocalDate toLocalDateResult = createdAt.toLocalDate();
    assertEquals("1970-01-01", toLocalDateResult.toString());
    assertEquals("Dr", actualCreateBookResult.getTitle());
    assertEquals("Isbn", actualCreateBookResult.getIsbn());
    assertEquals(1, actualCreateBookResult.getPublicationYear().intValue());
    assertEquals(1L, actualCreateBookResult.getAuthorId().longValue());
    assertEquals(1L, actualCreateBookResult.getId().longValue());
    assertSame(ofResult, toLocalDateResult);
  }
}
