async function handleLogin(event) {
    event.preventDefault(); //based on the ids of the input fields
    const username = document.getElementById("first").value.trim();
    const password = document.getElementById("password").value;

    const payload = {
        username: username,
        passwordHash: password
    };

    try { //calling the response from the backend to be appeneded to the database
        const response = await fetch("http://localhost:8081/api/user/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });

        const result = await response.json();
        if (result.success) {
            alert("Login successful!");
            // Send the data to the local storage where the database is
            localStorage.setItem('user', JSON.stringify(result.data));
            window.location.href = "Dashboard.html";
        } else { //error handlings
            alert("Login failed: " + result.message);
        }
    } catch (error) {
        alert("Error during login: " + error.message); //error message if the server isn't running
    }
} //ends the login function
window.addEventListener("DOMContentLoaded", () => {
    document.querySelector("form").addEventListener("submit", handleLogin);
});
