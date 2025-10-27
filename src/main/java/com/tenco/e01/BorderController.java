package com.tenco.e01;

// @RequestMappingHaHa(method = "GET" , path = "/users")
public class BorderController {

    @RequestMappingHaHa(method = "GET" , path = "/users")
    public void getBoard(){
        System.out.println("게시글 목룍 요청");
    }

    public static void main(String[] args) {
        BorderController borderController = new BorderController();
        borderController.getBoard();
    }
}
