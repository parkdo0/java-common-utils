# java-common-utils

실무에서 반복 사용하는 유틸리티 클래스 모음

## 구성

### DateUtils
- LocalDateTime 기반 날짜 처리 (Thread-Safe)
- 날짜 계산, 포맷 변환

### ValidationUtils  
- 이메일, 전화번호, 비밀번호 검증
- Pattern 재사용으로 성능 최적화

### StringUtils
- 전화번호/이메일 마스킹 (개인정보 보호)
- camelCase ↔ snake_case 변환
- null-safe 문자열 처리

## 사용 예시

```java
// 날짜
String today = DateUtils.getCurrentDate(); // "2025-12-17"

// 검증
boolean valid = ValidationUtils.isValidEmail("test@test.com");

// 마스킹
String masked = StringUtils.maskPhoneNumber("010-1234-5678"); 
// "010-****-5678"
```

## 테스트 실행

```bash
mvn test
```

## 기술 스택

- Java 21
- JUnit 5
- Maven

## 설계 원칙

**Thread-Safety**
- SimpleDateFormat 대신 LocalDateTime 사용
- Pattern을 static final로 선언

**성능**
- 정규식 Pattern 재사용
- StringBuilder로 문자열 연결

**보안**
- 개인정보 마스킹 처리
