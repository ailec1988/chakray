package com.example.demo.model;

public class Address {

    private int id;
    private String name;
    private String street;
    private String countryCode;

    public Address(int id, String name, String street, String countryCode) {
        this.id = id;
        this.name = name;
        this.street = street;
        this.countryCode = countryCode;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getStreet() { return street; }
    public String getCountryCode() { return countryCode; }
}
