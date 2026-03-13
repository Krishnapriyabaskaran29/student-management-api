/**
 * course.js - Updated for Payment Flow
 */

const courseInfo = {
    'Java Fullstack': { fee: '25000', price: 25000, subjects: ['Core Java', 'Advanced Java', 'Spring Boot', 'MySQL', 'ReactJS'] },
    'Python Fullstack': { fee: '22000', price: 22000, subjects: ['Python Basics', 'Django Framework', 'REST APIs', 'PostgreSQL', 'Angular'] },
    'Data Analyst': { fee: '20000', price: 20000, subjects: ['Advanced Excel', 'SQL', 'Power BI', 'Tableau', 'Python for DA'] },
    'Data Science': { fee: '30000', price: 30000, subjects: ['Statistics', 'Machine Learning', 'Deep Learning', 'NLP', 'Data Visualization'] }
};

function openEnrollment(name) {
    const modal = document.getElementById('enrollModal');
    const data = courseInfo[name];
    if (!data) return;

    document.getElementById('modalTitle').innerText = name;
    document.getElementById('modalFee').innerText = `₹${data.fee}`;

    const list = document.getElementById('syllabusList');
    list.innerHTML = '';
    data.subjects.forEach(sub => {
        let li = document.createElement('li');
        li.innerText = sub;
        list.appendChild(li);
    });

    // Storage-la save panrom, so payment page-la eduthukalaam
    localStorage.setItem('selectedCourse', name);
    localStorage.setItem('selectedFee', data.price);

    modal.style.display = "block";
}

function closeModal() {
    document.getElementById('enrollModal').style.display = "none";
}

/**
 * Enrollment Confirm - Redirects to Payment
 */
function confirmEnrollment() {
    const userId = localStorage.getItem('userId');
    if (!userId) {
        alert("Please login first!");
        window.location.href = "../Login/login.html";
        return;
    }

    // Modal-la "Confirm" click panna direct-ah payment-ku anupunga
    // Database update-ah payment.html-la irukka fetch pathukidum
    window.location.href = "payment.html"; 
}

window.onclick = function(event) {
    const modal = document.getElementById('enrollModal');
    if (event.target == modal) {
        closeModal();
    }
}