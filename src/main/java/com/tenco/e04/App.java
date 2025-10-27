package com.tenco.e04;

import java.lang.reflect.Method;

public class App {

    // 정적 메서드
    public static void findMethod(Object controller, String requestPath) throws Exception{
        Class<?> clazz = controller.getClass();

        Method[] methods = clazz.getMethods();

        for(Method method : methods){
            method.invoke(controller);
        }
    }

    public static void main(String[] args) {

    }
}
