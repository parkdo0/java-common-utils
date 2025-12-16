package com.doyoung.common.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidationUtilsTest {
    
    @Test
    void isValidEmail은_올바른_이메일을_통과시킨다() {
        assertTrue(ValidationUtils.isValidEmail("test@test.com"));
        assertTrue(ValidationUtils.isValidEmail("user.name@example.co.kr"));
        assertTrue(ValidationUtils.isValidEmail("test+tag@domain.org"));
    }
    
    @Test
    void isValidEmail은_잘못된_이메일을_거부한다() {
        assertFalse(ValidationUtils.isValidEmail("invalid"));
        assertFalse(ValidationUtils.isValidEmail("@test.com"));
        assertFalse(ValidationUtils.isValidEmail("test@"));
        assertFalse(ValidationUtils.isValidEmail(null));
        assertFalse(ValidationUtils.isValidEmail(""));
    }
    
    @Test
    void isValidPhoneNumber는_한국_휴대폰_번호를_검증한다() {
        assertTrue(ValidationUtils.isValidPhoneNumber("010-1234-5678"));
        assertTrue(ValidationUtils.isValidPhoneNumber("01012345678"));
        assertTrue(ValidationUtils.isValidPhoneNumber("011-123-4567"));
    }
    
    @Test
    void isValidPhoneNumber는_잘못된_한국_휴대폰_번호를_거부한다() {
        assertFalse(ValidationUtils.isValidPhoneNumber("02-1234-5678")); // 지역번호
        assertFalse(ValidationUtils.isValidPhoneNumber("12345678"));
        assertFalse(ValidationUtils.isValidPhoneNumber(null));
    }
    
    @Test
    void isEmpty는_null과_공백을_true로_판단한다() {
        assertTrue(ValidationUtils.isEmpty(null));
        assertTrue(ValidationUtils.isEmpty(""));
        assertTrue(ValidationUtils.isEmpty("   "));
        assertFalse(ValidationUtils.isEmpty("text"));
    }
    
    @Test
    void isNumeric은_숫자_문자열만_통과시킨다() {
        assertTrue(ValidationUtils.isNumeric("12345"));
        assertTrue(ValidationUtils.isNumeric("-100"));
        assertFalse(ValidationUtils.isNumeric("123.45"));
        assertFalse(ValidationUtils.isNumeric("abc"));
        assertFalse(ValidationUtils.isNumeric(null));
    }
    
    @Test
    void isStrongPassword는_강한_비밀번호만_통과시킨다() {
        assertTrue(ValidationUtils.isStrongPassword("Password1!"));
        assertTrue(ValidationUtils.isStrongPassword("Test1234@"));
        
        assertFalse(ValidationUtils.isStrongPassword("password")); // 대문자 없음
        assertFalse(ValidationUtils.isStrongPassword("PASSWORD")); // 소문자 없음
        assertFalse(ValidationUtils.isStrongPassword("Password")); // 숫자 없음
        assertFalse(ValidationUtils.isStrongPassword("Password1")); // 특수문자 없음
        assertFalse(ValidationUtils.isStrongPassword("Pass1!")); // 8자 미만
    }
}
