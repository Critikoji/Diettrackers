async function handleRegister(event) {
    event.preventDefault();

    let fullName = document.getElementById('name').value.trim();
    let dateOfBirth = document.getElementById('dateOfBirth').value;
    let gender = document.getElementById('gender').value;
    let weight = parseFloat(document.getElementById('weight').value.trim());
    let heightFeet = parseFloat(document.getElementById('height').value.trim());
    let username = document.getElementById('username').value.trim();
    let password = document.getElementById('password').value;

    // this will splits the names and surnames so you can write the full name 
    let names = fullName.split(' ');
    let firstName = names[0] || '';
    let surname = names.slice(1).join(' ') || '';

    // Convert height in feet to cm (1 foot = 30.48 cm)
    let heightCm = heightFeet * 30.48;

    // const to send the data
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

    try { //requests located in the backend
        const response = await fetch('http://localhost:8081/api/user/register', {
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
