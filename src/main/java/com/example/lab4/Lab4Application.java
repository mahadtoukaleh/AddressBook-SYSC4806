package com.example.lab4;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Lab4Application {

    public static void main(String[] args) {
        SpringApplication.run(Lab4Application.class, args);
    }

    @Bean
    public CommandLineRunner displayBooks(AddressBookRepository repo) {
        // make buddy infos, create address book, add buddies to addressbook, save it to repository, display it.
        return args -> {
            AddressBook ab = new AddressBook();
            ab.addBuddy(new BuddyInfo("Mahad", "3432023576"));
            ab.addBuddy(new BuddyInfo("JOEY", "611-525-1111"));
            ab = repo.save(ab); // cascade saves buddies

            System.out.println("Saved AddressBook with id = " + ab.getId());
            ab.getBuddies().forEach(System.out::println);
        };
    }
}
