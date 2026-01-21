package com.graey.springboot_security.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @RequestMapping("/api/secured")
    public String secured() {
        return "This is a secured endpoint";
    }
}
