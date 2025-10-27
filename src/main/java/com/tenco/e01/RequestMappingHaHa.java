package com.tenco.e01;

// 직접 커스텀 어노테이션 만들어보기
// 1. interface 앞에 @ 가 있어야 한다
// 2. 이 어노테이션 어디에 쓸 수 있을지 정의 한다 (Target 설정)
// 3. 어노테이션을 어디까지 유효하게 설정 할 것인가 -> 
// 자바 파일 -> .java ---> class 컴파일 시점 ---> 런 타입 (Data Area)
// 4. 필수 , 선택 속성 정의 가능
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// TYPE -> 클래스나 인터페이스에서 사용 가능
@Target({ElementType.METHOD,ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface RequestMappingHaHa {
    String method();
    String path();
    String description() default  "" ; // 선택 속성
}
