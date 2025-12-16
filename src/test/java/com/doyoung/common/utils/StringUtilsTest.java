package com.doyoung.common.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {
    
    @Test
    void maskPhoneNumber는_11자리_번호를_마스킹한다() {
        assertEquals("010-****-5678", StringUtils.maskPhoneNumber("010-1234-5678"));
        assertEquals("010-****-5678", StringUtils.maskPhoneNumber("01012345678"));
    }
    
    @Test
    void maskPhoneNumber는_10자리_번호를_마스킹한다() {
        assertEquals("011-***-4567", StringUtils.maskPhoneNumber("011-123-4567"));
        assertEquals("016-***-4567", StringUtils.maskPhoneNumber("0161234567"));
    }
    
    @Test
    void maskPhoneNumber는_짧은_문자열을_그대로_반환한다() {
        assertNull(StringUtils.maskPhoneNumber(null));
        assertEquals("12345", StringUtils.maskPhoneNumber("12345"));
    }
    
    @Test
    void maskEmail은_이메일을_마스킹한다() {
        assertEquals("tes*****om@test.com", StringUtils.maskEmail("testdom@test.com"));
        assertEquals("use*****me@mail.com", StringUtils.maskEmail("username@mail.com"));
    }
    
    @Test
    void maskEmail은_짧은_이메일을_마스킹한다() {
        assertEquals("a***@test.com", StringUtils.maskEmail("abc@test.com"));
    }
    
    @Test
    void maskEmail은_잘못된_형식을_그대로_반환한다() {
        assertNull(StringUtils.maskEmail(null));
        assertEquals("invalid", StringUtils.maskEmail("invalid"));
    }
    
    @Test
    void camelToSnake는_케이스를_변환한다() {
        assertEquals("user_name", StringUtils.camelToSnake("userName"));
        assertEquals("created_at", StringUtils.camelToSnake("createdAt"));
        assertEquals("user_id", StringUtils.camelToSnake("userId"));
    }
    
    @Test
    void camelToSnake는_null을_처리한다() {
        assertNull(StringUtils.camelToSnake(null));
    }
    
    @Test
    void join은_문자열을_연결한다() {
        assertEquals("A, B, C", StringUtils.join(", ", "A", "B", "C"));
        assertEquals("1-2-3", StringUtils.join("-", "1", "2", "3"));
        assertEquals("A", StringUtils.join(", ", "A"));
    }
    
    @Test
    void join은_빈_배열을_처리한다() {
        assertEquals("", StringUtils.join(", "));
        assertEquals("", StringUtils.join(", ", (String[]) null));
    }
    
    @Test
    void equals는_null_safe하게_비교한다() {
        assertTrue(StringUtils.equals(null, null));
        assertFalse(StringUtils.equals("A", null));
        assertFalse(StringUtils.equals(null, "A"));
        assertTrue(StringUtils.equals("A", "A"));
        assertFalse(StringUtils.equals("A", "B"));
    }
    
    @Test
    void equals는_대소문자를_구분한다() {
        assertFalse(StringUtils.equals("Test", "test"));
    }
}
