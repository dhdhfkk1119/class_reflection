package com.tenco.e02;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String path = scanner.nextLine();
        UserController ur = new UserController();

        if(path.equals("/login")){
            ur.login();
        }else if(path.equals("/join")){
            ur.join();
        }else if(path.equals("/logout")){
            ur.logout();
        }

    }
}
