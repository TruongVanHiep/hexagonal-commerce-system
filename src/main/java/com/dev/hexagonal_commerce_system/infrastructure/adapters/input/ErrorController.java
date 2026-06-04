package com.dev.hexagonal_commerce_system.infrastructure.adapters.input;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ErrorController {


    @GetMapping("/403")
    public String accessDenied() {
        return "403"; 
    }
}
