package com.example.lab4;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class AddressBook {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "address_book_id")
    private List<BuddyInfo> buddies = new ArrayList<>();

    public AddressBook() {}

    public Long getId() { return id; }

    public List<BuddyInfo> getBuddies() { return buddies; }

    public void setBuddies(List<BuddyInfo> buddies) { this.buddies = buddies; }

    public void addBuddy(BuddyInfo buddy) {
        if (buddy != null) buddies.add(buddy);
    }

    public void removeBuddyById(Long buddyId) {
        buddies.removeIf(b -> b.getId().equals(buddyId));
    }

    @Override
    public String toString() {
        return "AddressBook{id=" + id + ", buddies=" + buddies + "}";
    }
}
