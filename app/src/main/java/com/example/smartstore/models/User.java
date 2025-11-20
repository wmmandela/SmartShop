package com.example.smartstore.models;

public class User {
    public String name, email, password;
    public boolean isAdmin; // NEW FIELD

    // Required empty constructor for Firebase
    public User() {}

    // Constructor for regular user (isAdmin = false)
    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.isAdmin = false;
    }

    // Constructor with isAdmin flag (for admin creation)
    public User(String name, String email, String password, boolean isAdmin) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.isAdmin = isAdmin;
    }
}
