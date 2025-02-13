package com.example.bookstore.controller;

import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.example.bookstore.service.OldJavaService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(classes = {OldJavaController.class})
@ExtendWith(SpringExtension.class)
class OldJavaControllerDiffblueTest {
  @Autowired
  private OldJavaController oldJavaController;

  @MockBean
  private OldJavaService oldJavaService;

  /**
   * Test {@link OldJavaController#generateAlphanumericString(int)}.
   * <p>
   * Method under test: {@link OldJavaController#generateAlphanumericString(int)}
   */
  @Test
  @DisplayName("Test generateAlphanumericString(int)")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({
      "java.lang.String com.example.bookstore.controller.OldJavaController.generateAlphanumericString(int)"})
  void testGenerateAlphanumericString() throws Exception {
    // Arrange
    when(oldJavaService.generateAlphanumericString(anyInt())).thenReturn("Generate Alphanumeric String");
    MockHttpServletRequestBuilder getResult = MockMvcRequestBuilders.get("/api/old-java/alphanumeric");
    MockHttpServletRequestBuilder requestBuilder = getResult.param("length", String.valueOf(1));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(oldJavaController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
        .andExpect(MockMvcResultMatchers.content().string("Generate Alphanumeric String"));
  }

  /**
   * Test {@link OldJavaController#generateSymbolLetterString(int)}.
   * <p>
   * Method under test: {@link OldJavaController#generateSymbolLetterString(int)}
   */
  @Test
  @DisplayName("Test generateSymbolLetterString(int)")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({
      "java.lang.String com.example.bookstore.controller.OldJavaController.generateSymbolLetterString(int)"})
  void testGenerateSymbolLetterString() throws Exception {
    // Arrange
    when(oldJavaService.generateSymbolLetterString(anyInt())).thenReturn("Generate Symbol Letter String");
    MockHttpServletRequestBuilder getResult = MockMvcRequestBuilders.get("/api/old-java/alphasymbol");
    MockHttpServletRequestBuilder requestBuilder = getResult.param("length", String.valueOf(1));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(oldJavaController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
        .andExpect(MockMvcResultMatchers.content().string("Generate Symbol Letter String"));
  }

  /**
   * Test {@link OldJavaController#doOldJavaMath()}.
   * <p>
   * Method under test: {@link OldJavaController#doOldJavaMath()}
   */
  @Test
  @DisplayName("Test doOldJavaMath()")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.lang.String com.example.bookstore.controller.OldJavaController.doOldJavaMath()"})
  void testDoOldJavaMath() throws Exception {
    // Arrange
    when(oldJavaService.doOldJavaBasics()).thenReturn("Do Old Java Basics");
    MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/old-java/old-math");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(oldJavaController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
        .andExpect(MockMvcResultMatchers.content().string("Do Old Java Basics"));
  }

  /**
   * Test {@link OldJavaController#doUnsafe()}.
   * <p>
   * Method under test: {@link OldJavaController#doUnsafe()}
   */
  @Test
  @DisplayName("Test doUnsafe()")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.lang.String com.example.bookstore.controller.OldJavaController.doUnsafe()"})
  void testDoUnsafe() throws Exception {
    // Arrange
    when(oldJavaService.doOldJavaBasics()).thenReturn("Do Old Java Basics");
    MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/old-java/unsafe");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(oldJavaController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("text/plain;charset=ISO-8859-1"))
        .andExpect(MockMvcResultMatchers.content().string("Do Old Java Basics"));
  }
}
