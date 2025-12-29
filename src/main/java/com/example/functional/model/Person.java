package com.example.functional.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * Person model with JSR-303 Bean Validation annotations.
 *
 * Demonstrates two validation approaches in functional endpoints:
 *
 * 1. Custom Validation (PersonValidator):
 *    - Define custom logic for validation
 *    - Manually validate object and throw exception if errors found
 *
 * 2. JSR-303 Bean Validation (This Class):
 *    - Use standard annotations like @NotNull, @Min for common validation
 *    - Leverages Spring's validator interface and binding result
 *
 * Validation Rules:
 * - name: Cannot be null (must be provided)
 * - age: Must be at least 18
 */
public class Person {

    /**
     * Person's name.
     * Validated with @NotNull - name cannot be null.
     */
    @NotNull(message = "Name cannot be null")
    private String name;

    /**
     * Person's age.
     * Validated with @Min(18) - age must be at least 18.
     */
    @Min(value = 18, message = "Age must be at least 18")
    private int age;

    /**
     * Default constructor required for JSON deserialization.
     */
    public Person() {
    }

    /**
     * Constructor with all fields.
     *
     * @param name The person's name
     * @param age  The person's age
     */
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters and Setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
