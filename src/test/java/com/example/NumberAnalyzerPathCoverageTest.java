package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberAnalyzerPathCoverageTest {

    @Test
    void path1_evenEven_returnsHigh() {
        assertEquals("HIGH", NumberAnalyzer.analyzeTwoNumbers(2, 4));
    }

    @Test
    void path2_evenOdd_returnsLow() {
        assertEquals("LOW", NumberAnalyzer.analyzeTwoNumbers(2, 3));
    }

    @Test
    void path3_oddEven_returnsLow() {
        assertEquals("LOW", NumberAnalyzer.analyzeTwoNumbers(1, 4));
    }

    @Test
    void path4_oddOdd_returnsLow() {
        assertEquals("LOW", NumberAnalyzer.analyzeTwoNumbers(1, 3));
    }
}
