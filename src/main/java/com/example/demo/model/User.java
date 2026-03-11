package com.example.demo.model;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class User {

    private UUID id;
    private String email;
    private String name;
    private String phone;
    private String password;
    private String taxId;
    private LocalDateTime createdAt;
    private List<Address> addresses;

    public User(UUID id, String email, String name, String phone,
                String password, String taxId, LocalDateTime createdAt,
                List<Address> addresses) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.phone = phone;
        this.password = password;
        this.taxId = taxId;
        this.createdAt = createdAt;
        this.addresses = addresses;
    }

    public UUID getId() { return id; }
    public String getEmail() { return email; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getPassword() { return password; }
    public String getTaxId() { return taxId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<Address> getAddresses() { return addresses; }
}
