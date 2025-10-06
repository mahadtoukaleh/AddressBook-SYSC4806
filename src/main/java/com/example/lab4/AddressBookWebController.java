package com.example.lab4;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class AddressBookWebController {

    private final AddressBookRepository addressBookRepository;

    public AddressBookWebController(AddressBookRepository addressBookRepository) {
        this.addressBookRepository = addressBookRepository;
    }

    @GetMapping("/addressbook")
    public String viewAddressBook(@RequestParam("id") Long id, Model model) {
        Optional<AddressBook> optionalBook = addressBookRepository.findById(id);

        if (optionalBook.isPresent()) {
            AddressBook book = optionalBook.get();
            model.addAttribute("addressBook", book);
            model.addAttribute("buddies", book.getBuddies());
        } else {
            model.addAttribute("addressBook", null);
            model.addAttribute("errorMessage", "AddressBook with ID " + id + " not found.");
        }

        return "book";
    }
}
