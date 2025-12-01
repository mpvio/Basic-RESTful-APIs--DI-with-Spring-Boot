package com.example.my_demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
	public String helloWorld() {
		return "Hello, World!";
	}

    @GetMapping("/class")
    public BrokenHello brokenHello() {
        return new BrokenHello();
    }
}

class BrokenHello {
    private String hello;
    private String world;

    public BrokenHello() {
        this.hello = "Hello, ";
        this.world = "World!";
    }

    public String getHello() {
        return hello;
    }
    
    public String getWorld() {
        return world;
    }
}
