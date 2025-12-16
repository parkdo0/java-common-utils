package com.doyoung.common.utils;

import java.util.regex.Pattern;

/**
 * 입력값 검증 유틸리티
 * Pattern을 static final로 선언하여 재사용 (성능 향상)
 */
public class ValidationUtils {
    
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    
    private static final Pattern PHONE_PATTERN = 
        Pattern.compile("^01[0-9]-?[0-9]{3,4}-?[0-9]{4}$");

    /**
     * 이메일 형식 검증
     * 
     * @param email 검증할 이메일
     * @return 유효하면 true
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * 한국 휴대폰 번호 형식 검증 (010, 011, 016 등)
     * 
     * @param phone 검증할 전화번호 (하이픈 있어도 됨)
     * @return 유효하면 true
     */
    public static boolean isValidPhoneNumber(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * 문자열이 null이거나 공백인지 검증
     * 
     * @param str 검증할 문자열
     * @return null이거나 공백이면 true
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * 문자열이 숫자로만 구성되었는지 검증
     * 
     * @param str 검증할 문자열
     * @return 숫자 형식이면 true
     */
    public static boolean isNumeric(String str) {
        if (isEmpty(str)) {
            return false;
        }
        try {
            Long.parseLong(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * 비밀번호 강도 검증
     * 조건: 8자 이상, 대소문자 + 숫자 + 특수문자 포함
     * 
     * @param password 검증할 비밀번호
     * @return 강한 비밀번호 조건을 만족하면 true
     */
    public static boolean isStrongPassword(String password) {
        if (isEmpty(password)) {
            return false;
        }
        String pattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&#])[A-Za-z\\d@$!%*?&#]{8,}$";
        return Pattern.matches(pattern, password);
    }
}
