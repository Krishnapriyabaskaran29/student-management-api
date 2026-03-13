/**
 * admin.js - Admin Dashboard Logic
 * Functionality: Fetch all students, Search, and Conditional Display
 */

document.addEventListener('DOMContentLoaded', () => {
    fetchStudents();

    // Search bar listener
    const searchInput = document.getElementById('searchInput');
    if (searchInput) {
        searchInput.addEventListener('input', (e) => {
            filterTable(e.target.value.toLowerCase());
        });
    }
});

let allStudents = []; // Data-va store panni search-ku use panna

// 1. Backend-la irundhu ella student details-ah eduthu varuvom
async function fetchStudents() {
    const apiUrl = 'http://localhost:8080/api/student/all';
    
    try {
        const response = await fetch(apiUrl);
        if (response.ok) {
            allStudents = await response.json();
            displayStudents(allStudents);
        } else {
            console.error("Failed to fetch students");
        }
    } catch (error) {
        console.error("Error connecting to server:", error);
    }
}

// 2. Table-la data-va display panra logic
function displayStudents(students) {
    const tableBody = document.getElementById('studentTableBody');
    if (!tableBody) return;
    
    tableBody.innerHTML = ''; // Pazhaya data-va clear panrom

    students.forEach(student => {
        const row = document.createElement('tr');

        // Logic: Empty data handling (Null values-ah handle panrom)
        const courseDisplay = student.course ? student.course : "-";
        const feeDisplay = (student.fee && student.fee > 0) ? `₹${student.fee}` : "-";
        const modeDisplay = student.paymentMode ? student.paymentMode : "Pending";
        
        // Status color coding based on database 'status' column
        const statusClass = student.status === 'COMPLETED' ? 'status-paid' : 'status-pending';

        row.innerHTML = `
            <td>#${student.id}</td>
            <td>${student.name}</td>
            <td>${courseDisplay}</td>
            <td>${feeDisplay}</td>
            <td><span class="badge ${statusClass}">${modeDisplay}</span></td>
        `;
        tableBody.appendChild(row);
    });
}

// 3. Search / Filter Logic
function filterTable(query) {
    const filtered = allStudents.filter(s => 
        s.name.toLowerCase().includes(query) || 
        s.id.toString().includes(query) ||
        (s.course && s.course.toLowerCase().includes(query))
    );
    displayStudents(filtered);
}

// 4. Logout Functionality
function logOut() {
    localStorage.clear();
    window.location.href = "../Login/login.html"; 
}