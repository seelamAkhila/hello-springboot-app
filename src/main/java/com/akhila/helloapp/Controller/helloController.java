package com.akhila.helloapp.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloController {

    @GetMapping("/hello")
    public String Greetings(){
        return "Happy valentine's day";
    }
}
