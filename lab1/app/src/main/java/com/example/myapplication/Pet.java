package com.example.myapplication;

import java.util.Date;

// Abstract base class representing a generic pet
public abstract class Pet {

    // Common attributes shared by all pets
    private String name;
    private Date birthDate;

    // Constructor that sets name and uses the current date as birth date
    public Pet(String name) {
        this.name = name;
        this.birthDate = new Date();
    }

    // Constructor that sets both name and birth date
    public Pet(String name, Date birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    // Returns the pet's name
    public String getName() {
        return name;
    }

    // Updates the pet's name
    public void setName(String name) {
        this.name = name;
    }

    // Returns the pet's birth date
    public Date getBirthDate() {
        return birthDate;
    }

    // Updates the pet's birth date
    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    // Abstract method that must be implemented by all subclasses
    public abstract String speak();
}
