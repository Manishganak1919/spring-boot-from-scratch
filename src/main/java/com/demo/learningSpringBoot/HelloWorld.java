package com.demo.learningSpringBoot;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HelloWorld {
    @GetMapping("/")
    public String Hello(){
        return "Hello world";
    }
    @GetMapping("/post")
    public String MakePost(){
        return  "Hello this is post request";
    }
}
