const API_BASE = "http://localhost:8081";

async function handleRegister(event) {
    event.preventDefault();

    let fullName   = document.getElementById('name').value.trim();
    let dateOfBirth = document.getElementById('dateOfBirth').value;
    let gender     = document.getElementById('gender').value;
    let weight     = parseFloat(document.getElementById('weight').value.trim());
    let heightFeet = parseFloat(document.getElementById('height').value.trim());
    let username   = document.getElementById('username').value.trim();
    let password   = document.getElementById('password').value;

    let names     = fullName.split(' ');
    let firstName = names[0] || '';
    let surname   = names.slice(1).join(' ') || '';

    let heightCm = heightFeet * 30.48;

    const payload = {
        firstName: firstName,
        surname: surname,
        username: username,
        passwordHash: password,
        gender: gender,
        dateOfBirth: dateOfBirth,
        height: heightCm,
        weight: weight
    };

    try {
        const response = await fetch(`${API_BASE}/api/user/register`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });

        const result = await response.json();

        if (result.success) {
            alert('Registration successful! You can now login.');
            window.location.href = 'Login.html';
        } else {
            alert('Registration failed: ' + result.message);
        }
    } catch (error) {
        alert('Error during registration: ' + error.message);
    }
}

window.addEventListener('DOMContentLoaded', () => {
    document.querySelector('form').addEventListener('submit', handleRegister);
});
