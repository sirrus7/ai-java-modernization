package com.example.bookstore.controller;

import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.example.bookstore.dto.BookDTO;
import com.example.bookstore.dto.CreateBookDTO;
import com.example.bookstore.service.BookService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.util.ArrayList;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(classes = {BookController.class})
@ExtendWith(SpringExtension.class)
class BookControllerDiffblueTest {
  @Autowired
  private BookController bookController;

  @MockBean
  private BookService bookService;

  /**
   * Test {@link BookController#getAllBooks()}.
   * <p>
   * Method under test: {@link BookController#getAllBooks()}
   */
  @Test
  @DisplayName("Test getAllBooks()")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({
      "org.springframework.http.ResponseEntity com.example.bookstore.controller.BookController.getAllBooks()"})
  void testGetAllBooks() throws Exception {
    // Arrange
    when(bookService.getAllBooks()).thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/books");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(bookController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link BookController#createBook(CreateBookDTO)}.
   * <p>
   * Method under test: {@link BookController#createBook(CreateBookDTO)}
   */
  @Test
  @DisplayName("Test createBook(CreateBookDTO)")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({
      "org.springframework.http.ResponseEntity com.example.bookstore.controller.BookController.createBook(com.example.bookstore.dto.CreateBookDTO)"})
  void testCreateBook() throws Exception {
    // Arrange
    BookDTO bookDTO = new BookDTO();
    bookDTO.setAuthorId(1L);
    bookDTO.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    bookDTO.setId(1L);
    bookDTO.setIsbn("Isbn");
    bookDTO.setPublicationYear(1);
    bookDTO.setTitle("Dr");
    when(bookService.createBook(Mockito.<CreateBookDTO>any())).thenReturn(bookDTO);

    CreateBookDTO createBookDTO = new CreateBookDTO();
    createBookDTO.setAuthorId(1L);
    createBookDTO.setIsbn("Isbn");
    createBookDTO.setPublicationYear(1);
    createBookDTO.setTitle("Dr");
    String content = (new ObjectMapper()).writeValueAsString(createBookDTO);
    MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/api/books")
        .contentType(MediaType.APPLICATION_JSON)
        .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(bookController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content()
            .string(
                "{\"id\":1,\"title\":\"Dr\",\"isbn\":\"Isbn\",\"publicationYear\":1,\"authorId\":1,\"createdAt\":[1970,1,1,0,0]}"));
  }
}
