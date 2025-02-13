package com.example.bookstore.utility;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class ExampleOldJavaBasicsDiffblueTest {
  /**
   * Test new {@link ExampleOldJavaBasics} (default constructor).
   * <p>
   * Method under test: default or parameterless constructor of {@link ExampleOldJavaBasics}
   */
  @Test
  @DisplayName("Test new ExampleOldJavaBasics (default constructor)")
  @Tag("MaintainedByDiffblue")
  @MethodsUnderTest({"void com.example.bookstore.utility.ExampleOldJavaBasics.<init>()"})
  void testNewExampleOldJavaBasics() {
    // Arrange and Act
    ExampleOldJavaBasics actualExampleOldJavaBasics = new ExampleOldJavaBasics();

    // Assert
    assertEquals('c', actualExampleOldJavaBasics.c.charValue());
    assertEquals(1, actualExampleOldJavaBasics.i.intValue());
    assertEquals(1.0d, actualExampleOldJavaBasics.d.doubleValue());
    assertEquals(1.1f, actualExampleOldJavaBasics.f.floatValue());
    assertEquals((short) 12, actualExampleOldJavaBasics.sh.shortValue());
    assertEquals(1L, actualExampleOldJavaBasics.l.longValue());
    assertEquals((byte) 1, actualExampleOldJavaBasics.b.byteValue());
    assertEquals((short) 3, actualExampleOldJavaBasics.sh3.shortValue());
    assertEquals((short) 3, actualExampleOldJavaBasics.s3);
    assertTrue(actualExampleOldJavaBasics.bool);
  }
}
