package com.jason.blooddonor;

import jakarta.validation.constraints.*;

public class Donor {
    // describe the fields a donor has

    // we can add annotations for requirements
    @NotNull(message="Name is required")  // name must not be null
    @NotBlank(message="Name is required")  // name must not be blank
    @Size(min=2, max=50, message="Name must be at least 2 characters")  // name must be at least 2 characters but less than 50
    private String firstName;

    @Min(value=0, message="Age must be a positive number")  // age must be at least 0
    @Max(value=130, message="Age must be 130 or less")    // age must be less than 130
    private int age;

    @Min(value=5, message="Weight must be at least 5lbs")  // weight must be at least 5
    @Max(value=600, message="Weight must be 600lbs or less")  // weight must be 600 or less
    private int weight;

    public Donor() {}  // spring needs a constructor that doesn't have any arguments

    // getters and setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }
}

