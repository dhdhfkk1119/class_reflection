package com.tenco.e03;

public class ClassObject {
    Object object;

    public static void main(String[] args) throws ClassNotFoundException {
        // 프로그래밍 실행 시점에 특정 인스턴스(객체)에 설계도를 얻는 방법은
        // 3가지 방법이 있다

        // 1. 클래스 리터널
        Class<?> clazz1 = String.class;

        // 2. 인스턴스의 getClass 사용
        Class<?> clazz2 = "Hello".getClass();

        // 3.
        Class<?> clazz3 = Class.forName("java.lang.String");

    }
}
