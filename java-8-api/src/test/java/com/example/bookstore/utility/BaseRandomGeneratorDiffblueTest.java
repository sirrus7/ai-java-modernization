package com.example.bookstore.utility;

import static org.junit.jupiter.api.Assertions.assertThrows;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ContextConfiguration(classes = {AlphanumericRandomGenerator.class})
@ExtendWith(SpringExtension.class)
class BaseRandomGeneratorDiffblueTest {
  @Autowired
  private BaseRandomGenerator baseRandomGenerator;

  /**
   * Test {@link BaseRandomGenerator#validateLength(int)}.
   * <ul>
   *   <li>When minus one.</li>
   *   <li>Then throw {@link IllegalArgumentException}.</li>
   * </ul>
   * <p>
   * Method under test: {@link BaseRandomGenerator#validateLength(int)}
   */
  @Test
  @DisplayName("Test validateLength(int); when minus one; then throw IllegalArgumentException")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"void com.example.bookstore.utility.BaseRandomGenerator.validateLength(int)"})
  void testValidateLength_whenMinusOne_thenThrowIllegalArgumentException() {
    // Arrange, Act and Assert
    assertThrows(IllegalArgumentException.class, () -> baseRandomGenerator.validateLength(-1));
  }
}
