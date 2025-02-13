package com.example.bookstore.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.example.bookstore.utility.AlphanumericRandomGenerator;
import com.example.bookstore.utility.ExampleOldJavaBasics;
import com.example.bookstore.utility.SymbolLetterRandomGenerator;
import com.example.bookstore.utility.UnsafeOldJava;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ContextConfiguration(classes = {OldJavaService.class})
@ExtendWith(SpringExtension.class)
class OldJavaServiceDiffblueTest {
  @MockBean
  private AlphanumericRandomGenerator alphanumericRandomGenerator;

  @MockBean
  private ExampleOldJavaBasics exampleOldJavaBasics;

  @Autowired
  private OldJavaService oldJavaService;

  @MockBean
  private SymbolLetterRandomGenerator symbolLetterRandomGenerator;

  @MockBean
  private UnsafeOldJava unsafeOldJava;

  /**
   * Test {@link OldJavaService#generateAlphanumericString(int)}.
   * <p>
   * Method under test: {@link OldJavaService#generateAlphanumericString(int)}
   */
  @Test
  @DisplayName("Test generateAlphanumericString(int)")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.lang.String com.example.bookstore.service.OldJavaService.generateAlphanumericString(int)"})
  void testGenerateAlphanumericString() {
    // Arrange
    when(alphanumericRandomGenerator.generateRandomString(anyInt())).thenReturn("Generate Random String");

    // Act
    String actualGenerateAlphanumericStringResult = oldJavaService.generateAlphanumericString(3);

    // Assert
    verify(alphanumericRandomGenerator).generateRandomString(eq(3));
    assertEquals("Generate Random String", actualGenerateAlphanumericStringResult);
  }

  /**
   * Test {@link OldJavaService#generateSymbolLetterString(int)}.
   * <p>
   * Method under test: {@link OldJavaService#generateSymbolLetterString(int)}
   */
  @Test
  @DisplayName("Test generateSymbolLetterString(int)")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.lang.String com.example.bookstore.service.OldJavaService.generateSymbolLetterString(int)"})
  void testGenerateSymbolLetterString() {
    // Arrange
    when(symbolLetterRandomGenerator.generateRandomString(anyInt())).thenReturn("Generate Random String");

    // Act
    String actualGenerateSymbolLetterStringResult = oldJavaService.generateSymbolLetterString(3);

    // Assert
    verify(symbolLetterRandomGenerator).generateRandomString(eq(3));
    assertEquals("Generate Random String", actualGenerateSymbolLetterStringResult);
  }

  /**
   * Test {@link OldJavaService#doOldJavaBasics()}.
   * <p>
   * Method under test: {@link OldJavaService#doOldJavaBasics()}
   */
  @Test
  @DisplayName("Test doOldJavaBasics()")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.lang.String com.example.bookstore.service.OldJavaService.doOldJavaBasics()"})
  void testDoOldJavaBasics() {
    // Arrange
    doNothing().when(exampleOldJavaBasics).Divide();

    // Act
    String actualDoOldJavaBasicsResult = oldJavaService.doOldJavaBasics();

    // Assert
    verify(exampleOldJavaBasics).Divide();
    assertEquals("divide", actualDoOldJavaBasicsResult);
  }

  /**
   * Test {@link OldJavaService#doUnsafe()}.
   * <ul>
   *   <li>Given {@link UnsafeOldJava} {@link UnsafeOldJava#UnsafeAccess()} does nothing.</li>
   *   <li>Then return {@code bad}.</li>
   * </ul>
   * <p>
   * Method under test: {@link OldJavaService#doUnsafe()}
   */
  @Test
  @DisplayName("Test doUnsafe(); given UnsafeOldJava UnsafeAccess() does nothing; then return 'bad'")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.lang.String com.example.bookstore.service.OldJavaService.doUnsafe()"})
  void testDoUnsafe_givenUnsafeOldJavaUnsafeAccessDoesNothing_thenReturnBad() throws Exception {
    // Arrange
    doNothing().when(unsafeOldJava).UnsafeAccess();

    // Act
    String actualDoUnsafeResult = oldJavaService.doUnsafe();

    // Assert
    verify(unsafeOldJava).UnsafeAccess();
    assertEquals("bad", actualDoUnsafeResult);
  }

  /**
   * Test {@link OldJavaService#doUnsafe()}.
   * <ul>
   *   <li>Then throw {@link Exception}.</li>
   * </ul>
   * <p>
   * Method under test: {@link OldJavaService#doUnsafe()}
   */
  @Test
  @DisplayName("Test doUnsafe(); then throw Exception")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"java.lang.String com.example.bookstore.service.OldJavaService.doUnsafe()"})
  void testDoUnsafe_thenThrowException() throws Exception {
    // Arrange
    doThrow(new Exception("bad")).when(unsafeOldJava).UnsafeAccess();

    // Act and Assert
    assertThrows(Exception.class, () -> oldJavaService.doUnsafe());
    verify(unsafeOldJava).UnsafeAccess();
  }
}
