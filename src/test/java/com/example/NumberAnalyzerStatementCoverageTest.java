package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberAnalyzerStatementCoverageTest {

    @Test
    void shouldReturnHighWhenBothNumbersAreEven() {
        assertEquals("HIGH", NumberAnalyzer.analyzeTwoNumbers(2, 4));
    }

    @Test
    void shouldReturnLowWhenOneNumberIsEvenAndOneIsOdd() {
        assertEquals("LOW", NumberAnalyzer.analyzeTwoNumbers(2, 3));
    }
}
