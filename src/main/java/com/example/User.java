package com.example.smart_erp;

import jakarta.persistence.*;

@Entity
@Table(name = "app_users") // Database mein table ka naam
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username; // Student ID ya Name

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // STUDENT ya TEACHER

    // Getters and Setters
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}