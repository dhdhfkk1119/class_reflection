package com.tenco.e01;

public class Animal {
    void speak(){
        System.out.println("........WHO............");
    }

    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.speak();
    }
}

class Dog extends  Animal{
    @Override
    void speak() {
        System.out.println("멍멍");
    }

}
