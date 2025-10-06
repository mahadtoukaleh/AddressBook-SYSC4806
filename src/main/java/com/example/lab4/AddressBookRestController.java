package com.example.lab4;

import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/addressbooks")
public class AddressBookRestController {

    private final AddressBookRepository repo;

    public AddressBookRestController(AddressBookRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public Iterable<AddressBook> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Optional<AddressBook> getOne(@PathVariable Long id) {
        return repo.findById(id);
    }

    @PostMapping
    public AddressBook create(@RequestBody AddressBook ab) {
        return repo.save(ab);
    }

    @PostMapping("/{id}/buddies")
    public AddressBook addBuddy(@PathVariable Long id, @RequestBody BuddyInfo buddy) {
        return repo.findById(id).map(ab -> {
            ab.addBuddy(buddy);
            return repo.save(ab);
        }).orElseThrow(() -> new RuntimeException("AddressBook not found"));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
