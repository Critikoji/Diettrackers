const API_BASE = "http://localhost:8081";

async function handleLogin(event) {
    event.preventDefault();

    const username = document.getElementById("first").value.trim();
    const password = document.getElementById("password").value;

    const payload = {
        username: username,
        passwordHash: password
    };

    try {
        const response = await fetch(`${API_BASE}/api/user/login`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });

        const result = await response.json();

        if (result.success) {
            alert("Login successful!");

            const user = result.data;

            user.userId = user.userid || user.userId;

            localStorage.setItem('user', JSON.stringify(user));
            window.location.href = "Dashboard.html";
        } else {
            alert("Login failed: " + result.message);
        }
    } catch (error) {
        alert("Error during login: " + error.message);
    }
}

window.addEventListener("DOMContentLoaded", () => {
    document.querySelector("form").addEventListener("submit", handleLogin);
});
