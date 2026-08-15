package com.klu.MSAPI;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @GetMapping("/fallback/addition")
    public String additionFallback() {
        return "MSAddMicroService is DOWN. Please try again later.";
    }
}