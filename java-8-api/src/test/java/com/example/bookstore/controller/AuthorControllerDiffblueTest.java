package com.example.bookstore.controller;

import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.example.bookstore.dto.AuthorDTO;
import com.example.bookstore.dto.CreateAuthorDTO;
import com.example.bookstore.service.AuthorService;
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

@ContextConfiguration(classes = {AuthorController.class})
@ExtendWith(SpringExtension.class)
class AuthorControllerDiffblueTest {
  @Autowired
  private AuthorController authorController;

  @MockBean
  private AuthorService authorService;

  /**
   * Test {@link AuthorController#getAllAuthors()}.
   * <p>
   * Method under test: {@link AuthorController#getAllAuthors()}
   */
  @Test
  @DisplayName("Test getAllAuthors()")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({
      "org.springframework.http.ResponseEntity com.example.bookstore.controller.AuthorController.getAllAuthors()"})
  void testGetAllAuthors() throws Exception {
    // Arrange
    when(authorService.getAllAuthors()).thenReturn(new ArrayList<>());
    MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/authors");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content().string("[]"));
  }

  /**
   * Test {@link AuthorController#createAuthor(CreateAuthorDTO)}.
   * <p>
   * Method under test: {@link AuthorController#createAuthor(CreateAuthorDTO)}
   */
  @Test
  @DisplayName("Test createAuthor(CreateAuthorDTO)")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({
      "org.springframework.http.ResponseEntity com.example.bookstore.controller.AuthorController.createAuthor(com.example.bookstore.dto.CreateAuthorDTO)"})
  void testCreateAuthor() throws Exception {
    // Arrange
    AuthorDTO authorDTO = new AuthorDTO();
    authorDTO.setBooks(new ArrayList<>());
    authorDTO.setCreatedAt(LocalDate.of(1970, 1, 1).atStartOfDay());
    authorDTO.setEmail("jane.doe@example.org");
    authorDTO.setId(1L);
    authorDTO.setName("Name");
    when(authorService.createAuthor(Mockito.<CreateAuthorDTO>any())).thenReturn(authorDTO);

    CreateAuthorDTO createAuthorDTO = new CreateAuthorDTO();
    createAuthorDTO.setEmail("jane.doe@example.org");
    createAuthorDTO.setName("Name");
    String content = (new ObjectMapper()).writeValueAsString(createAuthorDTO);
    MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/api/authors")
        .contentType(MediaType.APPLICATION_JSON)
        .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(authorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(MockMvcResultMatchers.content()
            .string(
                "{\"id\":1,\"name\":\"Name\",\"email\":\"jane.doe@example.org\",\"createdAt\":[1970,1,1,0,0],\"books\":[]}"));
  }
}
