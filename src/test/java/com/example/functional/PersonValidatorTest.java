package com.example.functional;

import com.example.functional.model.Person;
import com.example.functional.validator.PersonValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for PersonValidator.
 *
 * Tests custom validation logic:
 * - Name cannot be empty
 * - Age must be 18 or older
 *
 * Validation in functional endpoints can use:
 * 1. Custom validators (like PersonValidator)
 * 2. JSR-303 Bean Validation annotations
 */
class PersonValidatorTest {

    private PersonValidator validator;

    @BeforeEach
    void setUp() {
        validator = new PersonValidator();
    }

    @Test
    @DisplayName("Should support Person class")
    void supports_PersonClass_ReturnsTrue() {
        assertTrue(validator.supports(Person.class));
    }

    @Test
    @DisplayName("Should not support other classes")
    void supports_OtherClass_ReturnsFalse() {
        assertFalse(validator.supports(String.class));
    }

    @Test
    @DisplayName("Should pass validation for valid person")
    void validate_ValidPerson_NoErrors() {
        // Arrange
        Person person = new Person("John Doe", 25);
        Errors errors = new BeanPropertyBindingResult(person, "person");

        // Act
        validator.validate(person, errors);

        // Assert
        assertFalse(errors.hasErrors());
    }

    @Test
    @DisplayName("Should fail validation for empty name")
    void validate_EmptyName_HasError() {
        // Arrange
        Person person = new Person("", 25);
        Errors errors = new BeanPropertyBindingResult(person, "person");

        // Act
        validator.validate(person, errors);

        // Assert
        assertTrue(errors.hasErrors());
        assertTrue(errors.hasFieldErrors("name"));
        assertEquals("Name cannot be empty", errors.getFieldError("name").getDefaultMessage());
    }

    @Test
    @DisplayName("Should fail validation for null name")
    void validate_NullName_HasError() {
        // Arrange
        Person person = new Person(null, 25);
        Errors errors = new BeanPropertyBindingResult(person, "person");

        // Act
        validator.validate(person, errors);

        // Assert
        assertTrue(errors.hasErrors());
        assertTrue(errors.hasFieldErrors("name"));
    }

    @Test
    @DisplayName("Should fail validation for age under 18")
    void validate_AgeUnder18_HasError() {
        // Arrange
        Person person = new Person("John Doe", 16);
        Errors errors = new BeanPropertyBindingResult(person, "person");

        // Act
        validator.validate(person, errors);

        // Assert
        assertTrue(errors.hasErrors());
        assertTrue(errors.hasFieldErrors("age"));
        assertEquals("Age must be 18 or older", errors.getFieldError("age").getDefaultMessage());
    }

    @Test
    @DisplayName("Should fail validation for exactly 17 years old")
    void validate_Age17_HasError() {
        // Arrange
        Person person = new Person("Jane Doe", 17);
        Errors errors = new BeanPropertyBindingResult(person, "person");

        // Act
        validator.validate(person, errors);

        // Assert
        assertTrue(errors.hasErrors());
        assertTrue(errors.hasFieldErrors("age"));
    }

    @Test
    @DisplayName("Should pass validation for exactly 18 years old")
    void validate_Age18_NoError() {
        // Arrange
        Person person = new Person("Jane Doe", 18);
        Errors errors = new BeanPropertyBindingResult(person, "person");

        // Act
        validator.validate(person, errors);

        // Assert
        assertFalse(errors.hasErrors());
    }

    @Test
    @DisplayName("Should have multiple errors for invalid name and age")
    void validate_InvalidNameAndAge_HasMultipleErrors() {
        // Arrange
        Person person = new Person("", 15);
        Errors errors = new BeanPropertyBindingResult(person, "person");

        // Act
        validator.validate(person, errors);

        // Assert
        assertTrue(errors.hasErrors());
        assertEquals(2, errors.getErrorCount());
        assertTrue(errors.hasFieldErrors("name"));
        assertTrue(errors.hasFieldErrors("age"));
    }
}
