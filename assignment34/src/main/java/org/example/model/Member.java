package org.example.model;

import java.time.LocalDate;

public class Member {
    private Long id;
    private String name;
    private String tier; // BASIC, PREMIUM, VIP
    private LocalDate expiryDate;

    public Member(Long id, String name, String tier, LocalDate expiryDate) {
        this.id = id;
        this.name = name;
        this.tier = tier;
        this.expiryDate = expiryDate;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getTier() { return tier; }
    public LocalDate getExpiryDate() { return expiryDate; }
}