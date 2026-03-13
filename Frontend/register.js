/**
 * register.js - Student Registration Logic
 * Handles Form Submission, Backend API Call, and Redirect
 */

document.addEventListener('DOMContentLoaded', () => {
    const registerForm = document.getElementById('registerForm');

    if (registerForm) {
        registerForm.addEventListener('submit', async function(event) {
            // 1. Page refresh aaguradha stop panrom
            event.preventDefault(); 

            // 2. Form values-ah edukkarom
            const name = document.getElementById('name').value;
            const email = document.getElementById('email').value;
            const password = document.getElementById('password').value;
            const dept = document.getElementById('dept').value; // Dropdown value

            // 3. Data-va JSON object-ah mathurom
            const studentData = {
                name: name,
                email: email,
                password: password,
                dept: dept
            };

            const apiUrl = 'http://localhost:8080/api/student/register';

            try {
                // 4. Backend-ku POST request anuppurom
                const response = await fetch(apiUrl, {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify(studentData)
                });

                if (response.ok) {
                    // 5. Success aana alert kaati login-ku redirect panrom
                    alert("Registration Successful! Please login to continue.");
                    window.location.href = "login.html"; 
                } else {
                    // 6. Backend error-ah handle panrom (e.g., Email already exists)
                    const errorMsg = await response.text();
                    alert("Registration Failed: " + errorMsg);
                }

            } catch (error) {
                // 7. Server connection prachanai check panrom
                console.error("Error connecting to server:", error);
                alert("Server down! Make sure Spring Boot is running on port 8080.");
            }
        });
    }
});