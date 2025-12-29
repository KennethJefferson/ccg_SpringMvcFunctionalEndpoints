package com.example.functional.model;

/**
 * User model for JSON response demonstration.
 *
 * In modern applications, APIs typically return JSON.
 * Spring MVC's HandlerFunction supports structured responses
 * using POJOs (Plain Old Java Objects).
 *
 * This class is serialized to JSON when returned in a ServerResponse:
 * ServerResponse.ok()
 *     .contentType(MediaType.APPLICATION_JSON)
 *     .body(new User(1L, "John Doe"));
 *
 * Results in: {"id": 1, "name": "John Doe"}
 */
public class User {

    private Long id;
    private String name;

    /**
     * Default constructor required for JSON deserialization.
     */
    public User() {
    }

    /**
     * Constructor with all fields.
     *
     * @param id   The user's unique identifier
     * @param name The user's display name
     */
    public User(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
