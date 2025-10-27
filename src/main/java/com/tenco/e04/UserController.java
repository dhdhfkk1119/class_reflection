package com.tenco.e04;

public class UserController {

    @RequestMapping(url = "/join")
    public void join() {
        System.out.println("join() 메서드 호출 됨");
    }

    @RequestMapping(url = "/login")
    public void login() {
        System.out.println("login() 메서드 호출 됨");
    }

    @RequestMapping(url = "/logout")
    public void logout() {
        System.out.println("logout() 메서드 호출 됨");
    }

    public void otherMethod(){
        System.out.println("...............");
    }


}
