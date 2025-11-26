// mealplan.js

const API_BASE = "http://localhost:8081/api";

function getLoggedInUserId() {
  const raw = localStorage.getItem("user");
  if (!raw) return null;
  try {
    const user = JSON.parse(raw);
    return user.userId ?? user.userid ?? user.id ?? null;
  } catch (e) {
    console.error("Failed to parse user from localStorage:", e);
    return null;
  }
}

async function fetchJson(url, options = {}) {
  const res = await fetch(url, options);
  if (!res.ok) {
    throw new Error(`HTTP ${res.status} for ${url}`);
  }
  return res.json();
}

function renderMealPlans(plans) {
  const list = document.getElementById("mealPlansList");
  if (!list) {
    console.warn("mealPlansList element not found.");
    return;
  }

  list.innerHTML = "";

  if (!plans || plans.length === 0) {
    const li = document.createElement("li");
    li.textContent = "No meal plans yet. Create one using the form above.";
    list.appendChild(li);
    return;
  }

  plans.forEach(plan => {
    const planId = plan.planId ?? plan.planid ?? plan.id;
    const name = plan.planName ?? plan.name ?? "Untitled plan";
    const description = plan.description ?? "";

    const li = document.createElement("li");
    li.classList.add("meal-plan-item");
    li.innerHTML = `
      <div>
        <strong>${name}</strong><br>
        <span>${description}</span>
      </div>
      <button type="button" class="delete-mealplan-btn">Delete</button>
    `;

    const deleteBtn = li.querySelector(".delete-mealplan-btn");
    if (deleteBtn && planId != null) {
      deleteBtn.addEventListener("click", () => deleteMealPlan(planId));
    }

    list.appendChild(li);
  });
}

async function loadMealPlans() {
  const userId = getLoggedInUserId();
  if (!userId) {
    console.warn("User not logged in – cannot load meal plans.");
    return;
  }

  try {
    const res = await fetchJson(`${API_BASE}/mealplan/user/${userId}`);
    if (!res.success) {
      throw new Error(res.message || "Failed to fetch meal plans");
    }
    renderMealPlans(res.data || []);
  } catch (err) {
    console.error("Error loading meal plans:", err);
  }
}

async function deleteMealPlan(planId) {
  if (!confirm("Are you sure you want to delete this meal plan?")) return;

  try {
    const res = await fetchJson(`${API_BASE}/mealplan/${planId}`, {
      method: "DELETE"
    });
    if (!res.success) {
      alert("Failed to delete meal plan: " + (res.message || "Unknown error"));
    } else {
      await loadMealPlans();
    }
  } catch (err) {
    console.error("Error deleting meal plan:", err);
    alert("Error deleting meal plan: " + err.message);
  }
}

async function handleMealPlanSubmit(event) {
  event.preventDefault();

  const userId = getLoggedInUserId();
  if (!userId) {
    alert("You must be logged in to create meal plans.");
    return;
  }

  const nameInput = document.getElementById("plan-name");
  const descInput = document.getElementById("plan-description");

  if (!nameInput || !descInput) {
    alert("Meal plan form inputs are missing from the page.");
    return;
  }

  const planName = nameInput.value.trim();
  const description = descInput.value.trim();

  if (!planName) {
    alert("Please enter a name for the meal plan.");
    return;
  }

  const payload = {
    userId: userId,
    planName: planName,
    description: description
  };

  try {
    const res = await fetchJson(`${API_BASE}/mealplan/create`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });

    if (!res.success) {
      alert("Failed to create meal plan: " + (res.message || "Unknown error"));
      return;
    }

    event.target.reset();
    await loadMealPlans();
  } catch (err) {
    console.error("Error creating meal plan:", err);
    alert("Error creating meal plan: " + err.message);
  }
}

document.addEventListener("DOMContentLoaded", () => {
  const form = document.getElementById("mealPlanForm");
  if (form) {
    form.addEventListener("submit", handleMealPlanSubmit);
  }
  loadMealPlans();
});
