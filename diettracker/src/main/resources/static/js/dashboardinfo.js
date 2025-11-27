document.addEventListener("DOMContentLoaded", () => {
    const storedUser = JSON.parse(localStorage.getItem("user") || "null");
    if (!storedUser || !storedUser.userId) {
        alert("Please log in first.");
        window.location.href = "Login.html";
        return;
    }
})

document.addEventListener("DOMContentLoaded", function () {

    const userData = JSON.parse(localStorage.getItem('user'));

    if (userData) {
        document.getElementById('userName').textContent =
            (userData.firstName || "") + " " + (userData.surname || "");

        let dob = new Date(userData.dateOfBirth);
        let now = new Date();
        let age = now.getFullYear() - dob.getFullYear();
        const m = now.getMonth() - dob.getMonth();
        if (m < 0 || (m === 0 && now.getDate() < dob.getDate())) {
            age--;
        }

        document.getElementById('age').textContent = 'Age: ' + age;
        document.getElementById('gender').textContent = 'Gender: ' + userData.gender;
        document.getElementById('weight').textContent = 'Weight: ' + userData.weight + ' kg';

        let heightCm = userData.height;
        if (typeof heightCm === "number") {
            document.getElementById('height').textContent =
                'Height: ' + heightCm.toFixed(2) + ' cm';
        } else {
            document.getElementById('height').textContent = 'Height: ' + heightCm;
        }
    }
});
