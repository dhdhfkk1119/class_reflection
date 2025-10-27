package com.tenco.e03;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class App {

    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Hello hello = new Hello();

        Class<?> clazz = hello.getClass();
        Method method = clazz.getDeclaredMethod("greeting");
        method.invoke(hello);

        // bye 메서드는 String 타입의 파라미터 1개를 가진 메서드 이다
        Method method1 = clazz.getDeclaredMethod("bye",String.class);

        method1.invoke(hello,"티모");
    }
}

/*
* Class 객체 : 런타임에 클래스의 설계도를 가져오는 방법 
* Method 객체 : Class 객체로 부터 특정 메서드의 정보를 가져오는 방법*/