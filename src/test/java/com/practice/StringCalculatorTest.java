package com.practice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StringCalculatorTest {
       private final StringCalculator calculator = new StringCalculator();

    @Test
    void emptyStringReturnsZero() {
        assertEquals(0, calculator.add(""));
    }
    @Test
void singleNumberReturnsItsValue() {
    assertEquals(1, calculator.add("1"));
}
@Test
void twoNumbersSeparatedByCommaReturnsSum() {
    assertEquals(3, calculator.add("1,2"));
}

@Test
void anyAmountOfNumbersReturnsSum() {
    assertEquals(6, calculator.add("1,2,3"));
    assertEquals(10, calculator.add("1,2,3,4"));
}
@Test 
void newlineCanbeUsedAsDelimiter() {
    assertEquals(6, calculator.add("1\n2,3"));
}
@Test
void customDelimiterSpecifiedAtStartIsSupported() {
    assertEquals(6, calculator.add("//;\n1;2;3"));
}
}