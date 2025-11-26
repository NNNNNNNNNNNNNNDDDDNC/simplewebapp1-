package com.jesse.simplewebapp1.controller;

// import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String greet(){
        System.out.println("I am here.......");
        return "Welcome to the home page !!!";
    }

    @RequestMapping("/about")
    public String about(){
        return "We don't teach spanish!!";
    }
}


// Setting up the controller layer of the SCR !!!!!!!!!!!!!!!!!!!!!!!!
//We can have multiple controller classes, it's not necessary we use one.