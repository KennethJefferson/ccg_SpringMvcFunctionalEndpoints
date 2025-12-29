/**
 * Spring MVC Functional Endpoints - Demo JavaScript
 *
 * Static resources in Spring MVC are files served to the client as-is
 * without additional server-side processing.
 *
 * Access this file at: http://localhost:8080/js/script.js
 */

// API Base URL
const API_BASE = 'http://localhost:8080';

/**
 * Fetches greeting from the functional endpoint
 * @param {string} name - Optional name parameter
 * @returns {Promise<string>} - The greeting message
 */
async function fetchGreeting(name = '') {
    const url = name
        ? `${API_BASE}/greeting?name=${encodeURIComponent(name)}`
        : `${API_BASE}/greeting`;

    try {
        const response = await fetch(url);
        const data = await response.text();
        console.log('Greeting:', data);
        return data;
    } catch (error) {
        console.error('Error fetching greeting:', error);
        throw error;
    }
}

/**
 * Fetches weather information for a city
 * @param {string} city - The city name
 * @returns {Promise<string>} - The weather message
 */
async function fetchWeather(city) {
    const url = `${API_BASE}/weather?city=${encodeURIComponent(city)}`;

    try {
        const response = await fetch(url);
        const data = await response.text();
        console.log('Weather:', data);
        return data;
    } catch (error) {
        console.error('Error fetching weather:', error);
        throw error;
    }
}

/**
 * Fetches user by ID from the functional endpoint
 * @param {string} userId - The user ID
 * @returns {Promise<string>} - The user information
 */
async function fetchUser(userId) {
    const url = `${API_BASE}/user/${userId}`;

    try {
        const response = await fetch(url);
        const data = await response.text();
        console.log('User:', data);
        return data;
    } catch (error) {
        console.error('Error fetching user:', error);
        throw error;
    }
}

/**
 * Fetches user as JSON from the API endpoint
 * @returns {Promise<Object>} - The user object
 */
async function fetchUserJson() {
    const url = `${API_BASE}/api/user`;

    try {
        const response = await fetch(url);
        const data = await response.json();
        console.log('User JSON:', data);
        return data;
    } catch (error) {
        console.error('Error fetching user JSON:', error);
        throw error;
    }
}

/**
 * Creates a new person via POST request
 * @param {Object} person - The person data {name, age}
 * @returns {Promise<string>} - The creation result
 */
async function createPerson(person) {
    const url = `${API_BASE}/api/person`;

    try {
        const response = await fetch(url, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(person),
        });
        const data = await response.text();
        console.log('Create Person Result:', data);
        return data;
    } catch (error) {
        console.error('Error creating person:', error);
        throw error;
    }
}

// Log when script is loaded
console.log('Spring MVC Functional Endpoints - Demo Script Loaded');
console.log('Available functions:');
console.log('  - fetchGreeting(name?)');
console.log('  - fetchWeather(city)');
console.log('  - fetchUser(userId)');
console.log('  - fetchUserJson()');
console.log('  - createPerson({name, age})');
