package org.example.javaspringproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyName {
    @GetMapping("/myname")
    public String myname()
    {
        return "Hello Hema😊";
    }
}
