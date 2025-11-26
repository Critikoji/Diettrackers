// Dashboardnutrition.js

const API_BASE = "http://localhost:8081/api";

function getLoggedInUserId() {
  const raw = localStorage.getItem("user");
  if (!raw) return null;

  try {
    const user = JSON.parse(raw);
    // Be tolerant of different property names from backend
    return user.userId ?? user.userid ?? user.id ?? null;
  } catch (e) {
    console.error("Failed to parse user from localStorage:", e);
    return null;
  }
}

async function fetchJson(url) {
  const res = await fetch(url);
  if (!res.ok) {
    throw new Error(`HTTP ${res.status} for ${url}`);
  }
  return res.json();
}

function buildFoodMap(foodList) {
  const map = new Map();
  foodList.forEach(food => {
    const foodId = food.foodId ?? food.foodid ?? food.id;
    if (foodId == null) return;
    map.set(foodId, food);
  });
  return map;
}

function getNumber(value, fallback = 0) {
  const n = Number(value);
  return Number.isFinite(n) ? n : fallback;
}

function resolveFoodName(food) {
  return (
    food.name ??
    food.foodName ??
    food.description ??
    `Food #${food.foodId ?? food.foodid ?? "?"}`
  );
}

function resolveNutrient(food, keyCandidates, fallback = 0) {
  for (const key of keyCandidates) {
    if (food[key] != null) return getNumber(food[key], fallback);
  }
  return fallback;
}

function createNutritionRow(entry, food, tableBody) {
  const quantity = getNumber(entry.quantity ?? entry.qty ?? 1, 1);

  const foodName = resolveFoodName(food);

  // Try multiple possible field names for each nutrient
  const caloriesPerUnit = resolveNutrient(food, ["calories", "kcal", "cal"]);
  const proteinPerUnit = resolveNutrient(food, ["protein", "proteinG", "protein_g"]);
  const carbsPerUnit   = resolveNutrient(food, ["carbs", "carbohydrates", "carbsG", "carbs_g"]);
  const fatPerUnit     = resolveNutrient(food, ["fat", "fatG", "fat_g"]);
  const sugarPerUnit   = resolveNutrient(food, ["sugar", "sugars", "sugarG", "sugar_g"]);
  const potassiumPerUnit = resolveNutrient(food, ["potassium", "potassiumMg", "potassium_mg"]);
  const fiberPerUnit   = resolveNutrient(food, ["fiber", "fibre", "fiberG", "fiber_g"]);

  const row = document.createElement("tr");
  row.innerHTML = `
    <td>${foodName}</td>
    <td>${(caloriesPerUnit * quantity).toFixed(1)}</td>
    <td>${(proteinPerUnit * quantity).toFixed(1)}</td>
    <td>${(carbsPerUnit * quantity).toFixed(1)}</td>
    <td>${(fatPerUnit * quantity).toFixed(1)}</td>
    <td>${(sugarPerUnit * quantity).toFixed(1)}</td>
    <td>${(potassiumPerUnit * quantity).toFixed(0)}</td>
    <td>${(fiberPerUnit * quantity).toFixed(1)}</td>
  `;
  tableBody.appendChild(row);
}

async function loadDashboardNutrition() {
  const tableBody = document.getElementById("nutritionTableBody");
  if (!tableBody) {
    console.warn("nutritionTableBody not found in DOM.");
    return;
  }

  // Clear any existing rows
  tableBody.innerHTML = "";

  const userId = getLoggedInUserId();
  if (!userId) {
    const row = document.createElement("tr");
    row.innerHTML = `<td colspan="8">You must be logged in to see your nutrition data.</td>`;
    tableBody.appendChild(row);
    return;
  }

  try {
    // Fetch diary entries and all food items in parallel
    const [diaryRes, foodRes] = await Promise.all([
      fetchJson(`${API_BASE}/diary/user/${userId}`),
      fetchJson(`${API_BASE}/food/all`)
    ]);

    if (!diaryRes.success) {
      throw new Error(diaryRes.message || "Failed to load diary entries");
    }
    if (!foodRes.success) {
      throw new Error(foodRes.message || "Failed to load food items");
    }

    const diaryEntries = diaryRes.data || [];
    const foods = foodRes.data || [];

    const foodMap = buildFoodMap(foods);

    if (diaryEntries.length === 0) {
      const row = document.createElement("tr");
      row.innerHTML = `<td colspan="8">No diary entries yet. Log a meal to see nutrition here.</td>`;
      tableBody.appendChild(row);
      return;
    }

    diaryEntries.forEach(entry => {
      const foodId = entry.foodId ?? entry.foodid;
      const food = foodMap.get(foodId);

      if (!food) {
        // If we can't find the food record, still show a basic row.
        const row = document.createElement("tr");
        row.innerHTML = `
          <td>Food ID ${foodId ?? "unknown"}</td>
          <td colspan="7">No detailed nutrition found for this food.</td>
        `;
        tableBody.appendChild(row);
        return;
      }

      createNutritionRow(entry, food, tableBody);
    });
  } catch (err) {
    console.error("Error loading dashboard nutrition:", err);
    const row = document.createElement("tr");
    row.innerHTML = `<td colspan="8">Error loading data: ${err.message}</td>`;
    tableBody.appendChild(row);
  }
}

document.addEventListener("DOMContentLoaded", loadDashboardNutrition);
