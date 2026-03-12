package com.example.demo.model;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonProperty;

public class User {

    private static final String TAX_ID_REGEX = "^[A-ZÑ&]{4}\\d{6}[A-Z0-9]{3}$";
    private static final String PHONE_REGEX = "^\\+?\\d{0,3}[-\\s.]?\\(?\\d{3}\\)?[-\\s.]?\\d{3}[-\\s.]?\\d{4}$";
    private UUID id;
    private String email;
    private String name;
    private String phone;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    private String taxId;
    private String createdAt;
    private List<Address> addresses;


    public User() {
        this.id = UUID.randomUUID();
    }
    public User(String email, String name, String phone,
                String password, String taxId, LocalDateTime createdAt,
                List<Address> addresses) {
        validateTaxId(taxId);
        validatePhone(phone);
        this.id = UUID.randomUUID();
        this.email = email;
        this.name = name;
        this.phone = phone;
        this.password = password;
        this.taxId = taxId;
        this.addresses = addresses;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        ZonedDateTime now = ZonedDateTime.now(ZoneId.of("Indian/Antananarivo"));
        this.createdAt = now.format(formatter);
    }

    private void validateTaxId(String taxId) {
        if (!taxId.matches(TAX_ID_REGEX)) {
            throw new IllegalArgumentException("taxId inválido. Deve seguir formato RFC.");
        }
    }

    private void validatePhone(String phone) {
         if (!phone.matches(PHONE_REGEX)) {
            throw new IllegalArgumentException("Telefone inválido. Deve ter 10 dígitos");
        }
    }

    // Getters
    public UUID getId() { return id; }
    public String getEmail() { return email; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getPassword() { return password; }
    public String getTaxId() { return taxId; }
    public String getCreatedAt() { return createdAt; }
    public List<Address> getAddresses() { return addresses; }

    // Setters (sem createdAt, pois é gerado automaticamente)
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) {
        validatePhone(phone);
        this.phone = phone;
    }
    public void setPassword(String password) { this.password = password; }
    public void setTaxId(String taxId){this.taxId = taxId;}
    public void setAddresses( List<Address>  addresses){this.addresses = addresses;}
}
