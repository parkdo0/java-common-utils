package com.doyoung.common.utils;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class DateUtilsTest {
    
    @Test
    void getCurrentDate는_yyyy_MM_dd_형식을_반환한다() {
        String date = DateUtils.getCurrentDate();
        assertTrue(date.matches("\\d{4}-\\d{2}-\\d{2}"));
    }
    
    @Test
    void getCurrentDateTime은_yyyy_MM_dd_HH_mm_ss_형식을_반환한다() {
        String dateTime = DateUtils.getCurrentDateTime();
        assertTrue(dateTime.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}"));
    }
    
    @Test
    void getDaysBetween은_두_날짜_간_일수를_계산한다() {
        LocalDateTime start = LocalDateTime.of(2025, 1, 1, 0, 0);
        LocalDateTime end = LocalDateTime.of(2025, 1, 10, 0, 0);
        
        assertEquals(9, DateUtils.getDaysBetween(start, end));
    }
    
    @Test
    void getDaysBetween은_역순이면_음수를_반환한다() {
        LocalDateTime start = LocalDateTime.of(2025, 1, 10, 0, 0);
        LocalDateTime end = LocalDateTime.of(2025, 1, 1, 0, 0);
        
        assertEquals(-9, DateUtils.getDaysBetween(start, end));
    }
    
    @Test
    void parseDate는_문자열을_LocalDate로_변환한다() {
        LocalDate date = DateUtils.parseDate("2025-12-17");
        
        assertEquals(2025, date.getYear());
        assertEquals(12, date.getMonthValue());
        assertEquals(17, date.getDayOfMonth());
    }
    
    @Test
    void addDays는_양수면_미래_날짜를_반환한다() {
        LocalDate base = LocalDate.of(2025, 1, 1);
        LocalDate result = DateUtils.addDays(base, 10);
        
        assertEquals(LocalDate.of(2025, 1, 11), result);
    }
    
    @Test
    void addDays는_음수면_과거_날짜를_반환한다() {
        LocalDate base = LocalDate.of(2025, 1, 10);
        LocalDate result = DateUtils.addDays(base, -5);
        
        assertEquals(LocalDate.of(2025, 1, 5), result);
    }
}
