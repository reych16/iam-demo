package com.reychel.iamdemo;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public Map<String, String> hello(Authentication auth) {
        return Map.of(
                "message", "Hello! You are authenticated",
                "user", auth.getName()
        );
    }
}
