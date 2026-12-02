package com.pratice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StringCalculatorTest {

    @Test
    void emptyStringReturnsZero() {
        StringCalculator calculator = new StringCalculator();
        assertEquals(0, calculator.add(""));
    }
    @Test
void singleNumberReturnsItsValue() {
    StringCalculator calculator = new StringCalculator();
    assertEquals(1, calculator.add("1"));
}
@Test
void twoNumbersSeparatedByCommaReturnsSum() {
    StringCalculator calculator = new StringCalculator();
    assertEquals(3, calculator.add("1,2"));
}
}