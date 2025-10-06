package com.example.lab4;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/", "/book"})
    public String showBookPage() {
        return "book";
    }
}
