package com.doyoung.common.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * 날짜/시간 유틸리티
 * SimpleDateFormat의 Thread-Safe 이슈를 피하기 위해 LocalDateTime 사용
 */
public class DateUtils {
    
    private static final DateTimeFormatter YYYY_MM_DD = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter YYYY_MM_DD_HH_MM_SS = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * 현재 날짜를 yyyy-MM-dd 형식으로 반환
     * 
     * @return 현재 날짜 문자열
     */
    public static String getCurrentDate() {
        return LocalDate.now().format(YYYY_MM_DD);
    }

    /**
     * 현재 날짜와 시간을 yyyy-MM-dd HH:mm:ss 형식으로 반환
     * 
     * @return 현재 날짜시간 문자열
     */
    public static String getCurrentDateTime() {
        return LocalDateTime.now().format(YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 두 날짜 간 일수 차이 계산
     * 
     * @param startDate 시작 날짜시간
     * @param endDate 종료 날짜시간
     * @return 일수 차이 (음수 가능)
     */
    public static long getDaysBetween(LocalDateTime startDate, LocalDateTime endDate) {
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    /**
     * yyyy-MM-dd 형식의 문자열을 LocalDate로 변환
     * 
     * @param dateStr 날짜 문자열
     * @return LocalDate 객체
     * @throws java.time.format.DateTimeParseException 형식이 맞지 않을 경우
     */
    public static LocalDate parseDate(String dateStr) {
        return LocalDate.parse(dateStr, YYYY_MM_DD);
    }

    /**
     * 기준 날짜에서 N일 후(또는 전) 날짜 계산
     * 
     * @param date 기준 날짜
     * @param days 더할 일수 (음수면 과거)
     * @return 계산된 날짜
     */
    public static LocalDate addDays(LocalDate date, int days) {
        return date.plusDays(days);
    }
}
