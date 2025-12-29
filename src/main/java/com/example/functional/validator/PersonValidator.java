package com.example.functional.validator;

import com.example.functional.model.Person;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

/**
 * Custom validator for Person objects.
 *
 * Demonstrates custom validation in Spring MVC functional endpoints.
 * This validator checks:
 * - If the name field is empty
 * - If the age is less than 18
 *
 * How it works:
 * 1. Custom validator defines validation logic
 * 2. PersonValidator manually validates the Person object
 * 3. If errors found, ServerWebInputException is thrown
 * 4. Results in 400 Bad Request response
 *
 * When to use Custom Validators:
 * - Domain-specific validation rules
 * - Complex validation logic that can't be expressed with annotations
 * - Cross-field validation (e.g., end date must be after start date)
 * - Validation that requires database lookups
 */
public class PersonValidator implements Validator {

    /**
     * Specifies which classes this validator supports.
     * This validator only supports Person objects.
     *
     * @param clazz The class to check
     * @return true if this validator supports the given class
     */
    @Override
    public boolean supports(Class<?> clazz) {
        return Person.class.isAssignableFrom(clazz);
    }

    /**
     * Validates a Person object and populates Errors if validation fails.
     *
     * Validation Rules:
     * 1. Name cannot be empty
     * 2. Age must be 18 or older
     *
     * @param target The object to validate (Person)
     * @param errors Errors object to populate with validation errors
     */
    @Override
    public void validate(Object target, Errors errors) {
        Person person = (Person) target;

        // Validate name field
        if (person.getName() == null || person.getName().trim().isEmpty()) {
            errors.rejectValue("name", "name.empty", "Name cannot be empty");
        }

        // Validate age field
        if (person.getAge() < 18) {
            errors.rejectValue("age", "age.tooYoung", "Age must be 18 or older");
        }
    }
}
