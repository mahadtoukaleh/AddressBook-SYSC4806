// src/main/java/com/example/lab4/HomeController.java
package com.example.lab4;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final AddressBookRepository repo;
    public HomeController(AddressBookRepository repo) { this.repo = repo; }

    @GetMapping({"/", "/book"})
    public String book(Model model) {
        model.addAttribute("books", repo.findAll());
        return "book";
    }
}
