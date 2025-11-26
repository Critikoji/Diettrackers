// js/Dashboardnutrition.js

const API_BASE = "http://localhost:8081";

document.addEventListener("DOMContentLoaded", () => {
  const storedUser = JSON.parse(localStorage.getItem("user") || "null");

  if (!storedUser || !storedUser.userId) {
    console.error("No logged-in user found in localStorage.");
    const tbody = document.getElementById("nutritionTableBody");
    if (tbody) {
      tbody.innerHTML =
        '<tr><td colspan="8">Please log in again – no user data found.</td></tr>';
    }
    return;
  }

  const userId = storedUser.userId;
  loadDashboardNutrition(userId);
});

async function loadDashboardNutrition(userId) {
  const tbody = document.getElementById("nutritionTableBody");
  if (!tbody) return;

  tbody.innerHTML = "<tr><td colspan='8'>Loading...</td></tr>";

  try {
    // 1) Load all foods once
    const foodsRes = await fetch(`${API_BASE}/api/food/all`);
    const foodsJson = await foodsRes.json();
    if (!foodsJson.success) {
      throw new Error(foodsJson.message || "Failed to fetch foods.");
    }
    const foods = foodsJson.data || [];

    // Map foodId -> food object
    const foodMap = new Map();
    foods.forEach((f) => {
      const id = f.foodId ?? f.foodid;
      if (id != null) {
        foodMap.set(id, f);
      }
    });

    // 2) Load all diary entries for this user
    const diaryRes = await fetch(`${API_BASE}/api/diary/user/${userId}`);
    const diaryJson = await diaryRes.json();
    if (!diaryJson.success) {
      throw new Error(diaryJson.message || "Failed to fetch diary entries.");
    }
    const entries = diaryJson.data || [];

    // 3) Clear table & populate
    tbody.innerHTML = "";

    if (!entries.length) {
      tbody.innerHTML =
        "<tr><td colspan='8'>No diary entries found. Add some meals!</td></tr>";
      return;
    }

    entries.forEach((entry) => {
      const foodId = entry.foodId ?? entry.foodid;
      const food = foodMap.get(foodId);
      if (!food) {
        // Skip if no food metadata
        return;
      }

      const quantity = Number(entry.quantity || 1);

      // Handle both camelCase and snake_case property names from FoodModel
      const name = food.foodName ?? food.foodname ?? "Unknown";

      const caloriesPerUnit = Number(food.calories ?? 0);
      const proteinPerUnit = Number(food.proteinG ?? food.protein_g ?? 0);
      const carbsPerUnit = Number(food.carbsG ?? food.carbs_g ?? 0);
      const fatsPerUnit = Number(food.fatsG ?? food.fats_g ?? 0);
      const sugarPerUnit = Number(food.sugarG ?? food.sugar_g ?? 0);
      const potassiumPerUnit = Number(
        food.potassiumMg ?? food.potassium_mg ?? 0
      );
      const fiberPerUnit = Number(food.fiberG ?? food.fiber_g ?? 0);

      const row = document.createElement("tr");
      row.innerHTML = `
        <td>${name} (x${quantity})</td>
        <td>${(caloriesPerUnit * quantity).toFixed(1)}</td>
        <td>${(proteinPerUnit * quantity).toFixed(1)}</td>
        <td>${(carbsPerUnit * quantity).toFixed(1)}</td>
        <td>${(fatsPerUnit * quantity).toFixed(1)}</td>
        <td>${(sugarPerUnit * quantity).toFixed(1)}</td>
        <td>${(potassiumPerUnit * quantity).toFixed(0)}</td>
        <td>${(fiberPerUnit * quantity).toFixed(1)}</td>
      `;
      tbody.appendChild(row);
    });
  } catch (err) {
    console.error("Error loading dashboard nutrition:", err);
    tbody.innerHTML = `<tr><td colspan="8">Error: ${
      err.message || "Could not load data."
    }</td></tr>`;
  }
}
