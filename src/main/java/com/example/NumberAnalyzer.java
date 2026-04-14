package com.example;

public class NumberAnalyzer {

    /**
     * Chương trình mẫu có:
     * - 1 vòng lặp for duyệt đúng 2 số
     * - 1 lệnh rẽ nhánh if/else trong vòng lặp
     * - 1 lệnh rẽ nhánh if/else sau vòng lặp
     *
     * Quy tắc chấm điểm:
     * - số chẵn: +2 điểm
     * - số lẻ: +1 điểm
     *
     * Kết quả:
     * - score >= 4  => HIGH
     * - score < 4   => LOW
     */
    public static String analyzeTwoNumbers(int first, int second) {
        int[] numbers = {first, second};
        int score = 0;

        for (int number : numbers) {
            if (number % 2 == 0) {
                score += 2;
            } else {
                score += 1;
            }
        }

        if (score >= 4) {
            return "HIGH";
        }
        return "LOW";
    }

    public static void main(String[] args) {
        String result = analyzeTwoNumbers(2, 3);
        System.out.println("Result: " + result);
    }
}
