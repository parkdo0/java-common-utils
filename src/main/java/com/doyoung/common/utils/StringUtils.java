package com.doyoung.common.utils;

/**
 * 문자열 처리 유틸리티
 * 개인정보 마스킹, 케이스 변환 등
 */
public class StringUtils {

    /**
     * 전화번호 마스킹 (개인정보 보호)
     * 
     * @param phone 마스킹할 전화번호
     * @return 마스킹된 전화번호 (예: 010-****-5678)
     */
    public static String maskPhoneNumber(String phone) {
        if (phone == null || phone.length() < 9) {
            return phone;
        }

        String clean = phone.replaceAll("-", "");

        if (clean.length() == 11) {
            return clean.substring(0, 3) + "-****-" + clean.substring(7);
        } else if (clean.length() == 10) {
            return clean.substring(0, 3) + "-***-" + clean.substring(6);
        }

        return phone;
    }

    /**
     * 이메일 마스킹 (개인정보 보호)
     * 
     * @param email 마스킹할 이메일
     * @return 마스킹된 이메일 (예: tes*****om@test.com)
     */
    public static String maskEmail(String email) {
        if (email == null || !email.contains("@")) {
            return email;
        }

        String[] parts = email.split("@");
        String local = parts[0];
        String domain = parts[1];

        if (local.length() <= 3) {
            return local.charAt(0) + "***@" + domain;
        }

        String masked = local.substring(0, 3) + "*****" + local.substring(local.length() - 2);
        return masked + "@" + domain;
    }

    /**
     * camelCase를 snake_case로 변환
     * 
     * @param camelCase 카멜케이스 문자열
     * @return 스네이크케이스 문자열
     */
    public static String camelToSnake(String camelCase) {
        if (camelCase == null) {
            return null;
        }
        return camelCase.replaceAll("([A-Z])", "_$1").toLowerCase();
    }

    /**
     * 문자열 배열을 구분자로 연결
     * StringBuilder 사용으로 String + 연산보다 효율적
     * 
     * @param delimiter 구분자
     * @param elements 연결할 문자열 배열
     * @return 구분자로 연결된 문자열
     */
    public static String join(String delimiter, String... elements) {
        if (elements == null || elements.length == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < elements.length; i++) {
            sb.append(elements[i]);
            if (i < elements.length - 1) {
                sb.append(delimiter);
            }
        }
        return sb.toString();
    }

    /**
     * null-safe 문자열 비교
     * 
     * @param str1 비교할 첫 번째 문자열
     * @param str2 비교할 두 번째 문자열
     * @return 같으면 true
     */
    public static boolean equals(String str1, String str2) {
        if (str1 == null && str2 == null) {
            return true;
        }
        if (str1 == null || str2 == null) {
            return false;
        }
        return str1.equals(str2);
    }
}
