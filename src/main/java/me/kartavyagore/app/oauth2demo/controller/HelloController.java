package me.kartavyagore.app.oauth2demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home(){
        return "Home";
    }

    @GetMapping("/hello")
    public String hello(){
        return "Hello world";
    }

    @GetMapping("/oauth")
    public String oauth2demo(){
        return "oauth2 implemented";
    }
}
