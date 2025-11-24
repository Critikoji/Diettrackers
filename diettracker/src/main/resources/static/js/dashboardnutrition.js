const API_BASE = "http://localhost:8081";

async function loadDashboardNutrition() {
    const user = JSON.parse(localStorage.getItem("user"));
    if (!user) {
        console.warn("No user in localStorage, redirecting to Login...");
        window.location.href = "Login.html";
        return;
    }

    const userId = user.userId;
    const nutritionTableBody = document.getElementById("nutritionTableBody");
    if (!nutritionTableBody) {
        console.error("nutritionTableBody element not found");
        return;
    }

    nutritionTableBody.innerHTML = "";

    try {
        const diaryRes = await fetch(`${API_BASE}/api/diary/user/${userId}`);
        const diaryJson = await diaryRes.json();

        if (!diaryJson.success) {
            alert("Could not load diary entries: " + diaryJson.message);
            return;
        }

        const entries = diaryJson.data || [];
        if (entries.length === 0) {
            const row = document.createElement("tr");
            row.innerHTML = `<td colspan="8">No diary entries yet. Log your first meal!</td>`;
            nutritionTableBody.appendChild(row);
            return;
        }

        const foodRes = await fetch(`${API_BASE}/api/food/all`);
        const foodJson = await foodRes.json();

        if (!foodJson.success) {
            alert("Could not load foods: " + foodJson.message);
            return;
        }

        const foods = foodJson.data || [];

        const foodById = {};
        foods.forEach(f => {
            foodById[f.foodId] = f;
        });

        entries.forEach(entry => {
            const food = foodById[entry.foodId];
            if (!food) {
                console.warn("No food found for foodId", entry.foodId);
                return;
            }

            const quantity = entry.quantity || 1;

            const calories   = (food.calories   || 0) * quantity;
            const protein    = (food.protein    || 0) * quantity;
            const carbs      = (food.carbs      || 0) * quantity;
            const fat        = (food.fat        || 0) * quantity;
            const sugar      = (food.sugar      || 0) * quantity;
            const potassium  = (food.potassium  || 0) * quantity;
            const fiber      = (food.fiber      || 0) * quantity;

            const row = document.createElement("tr");
            row.innerHTML = `
                <td>${food.name}</td>
                <td>${calories.toFixed(1)}</td>
                <td>${protein.toFixed(1)}</td>
                <td>${carbs.toFixed(1)}</td>
                <td>${fat.toFixed(1)}</td>
                <td>${sugar.toFixed(1)}</td>
                <td>${potassium.toFixed(0)}</td>
                <td>${fiber.toFixed(1)}</td>
            `;
            nutritionTableBody.appendChild(row);
        });

    } catch (err) {
        console.error(err);
        alert("Error loading dashboard nutrition: " + err.message);
    }
}

document.addEventListener("DOMContentLoaded", loadDashboardNutrition);
