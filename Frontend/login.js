async function loginUser(event) {
    if (event) event.preventDefault();

    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;
    const apiUrl = 'http://localhost:8080/api/student/login';

    try {
        const response = await fetch(apiUrl, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ email, password })
        });

        if (response.ok) {
            const student = await response.json();
            
            // ⭐ ROMBA MUKKIYAM: Student ID-ah save panrom
            localStorage.setItem('userId', student.id); 
            localStorage.setItem('userName', student.name);

            alert("Login Successful! Welcome " + student.name);
            
            // Path-ah check panni redirect pannunga
           
window.location.href = window.location.origin + "/Frontend/Home/home.html";

        } else {
            alert("Invalid Email or Password");
        }
    } catch (error) {
        alert("Server error! Spring Boot run aagudha-nu paarunga.");
    }
}

document.addEventListener('DOMContentLoaded', () => {
    const loginForm = document.querySelector('form');
    if (loginForm) loginForm.addEventListener('submit', loginUser);
});