import org.junit.jupiter.api.Assertions;
import org.mossimo.Task01_Task02;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class Task01_Task02_Test {

    // Task01
    @Test
    @DisplayName("Year 2024: divisible by 4 -> leap year")
    void testisLeapYear() {
        int year = 2024;
        boolean expected = true;
        boolean actual = Task01_Task02.isLeapYear(year);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Year 2000: divisible by 400 → leap year")
    void testLeapYear2000() {
        int year = 2000;
        boolean expected = true;
        boolean actual = Task01_Task02.isLeapYear(year);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Year 2100: divisible by 100 but not 400 → not a leap year")
    void testNonLeapYear2100() {
        int year = 2100;
        boolean expected = false;
        boolean actual = Task01_Task02.isLeapYear(year);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Year 2023: not divisible by 4 → not a leap year")
    void testNonLeapYear2023() {
        int year = 2023;
        boolean expected = false;
        boolean actual = Task01_Task02.isLeapYear(year);

        Assertions.assertEquals(expected, actual);
    }

    // Task02
    @Test
    @DisplayName("February in leap year (2000) → 29 days")
    void testFebLeapYear() {
        int year = 2000;
        int month = 2;
        int expected = 29;
        int actual = Task01_Task02.checkNumOfDays(year, month);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    @DisplayName("February in non-leap year (2025) → 28 days")
    void testFebNonLeapYear() {
        int year = 2025;
        int month = 2;
        int expected = 28;
        int actual = Task01_Task02.checkNumOfDays(year, month);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Month with 31 days (January 2025) → 31 days")
    void testMonth31Days() {
        int year = 2025;
        int month = 1;
        int expected = 31;
        int actual = Task01_Task02.checkNumOfDays(year, month);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Month with 30 days (April 2025) → 30 days")
    void testMonth30Days() {
        int year = 2025;
        int month = 4;
        int expected = 30;
        int actual = Task01_Task02.checkNumOfDays(year, month);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Invalid month (13) → 0 days")
    void testInvalidMonth() {
        int year = 2025;
        int month = 13;
        int expected = 0;
        int actual = Task01_Task02.checkNumOfDays(year, month);
        Assertions.assertEquals(expected, actual);
    }
}
