// goals.js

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

function renderGoals(goals) {
  const list = document.getElementById("goalsList");
  if (!list) {
    console.warn("goalsList element not found.");
    return;
  }

  list.innerHTML = "";

  if (!goals || goals.length === 0) {
    const li = document.createElement("li");
    li.textContent = "No goals yet. Add one using the form above.";
    list.appendChild(li);
    return;
  }

  goals.forEach(goal => {
    const goalId = goal.goalId ?? goal.goalid ?? goal.id;
    const nutrient = goal.nutrient ?? "Unknown nutrient";
    const target =
      goal.target ?? goal.targetValue ?? goal.target_value ?? "N/A";
    const startDate = goal.startDate ?? goal.start_date ?? "";
    const endDate = goal.endDate ?? goal.end_date ?? "";

    const li = document.createElement("li");
    li.classList.add("goal-item");
    li.innerHTML = `
      <span>
        <strong>${nutrient}</strong> – Target: ${target}
        (${startDate || "?"} to ${endDate || "?"})
      </span>
      <button type="button" class="delete-goal-btn">Delete</button>
    `;

    const deleteBtn = li.querySelector(".delete-goal-btn");
    if (deleteBtn && goalId != null) {
      deleteBtn.addEventListener("click", () => deleteGoal(goalId));
    }

    list.appendChild(li);
  });
}

async function loadGoals() {
  const userId = getLoggedInUserId();
  if (!userId) {
    console.warn("User not logged in – cannot load goals.");
    return;
  }

  try {
    const res = await fetchJson(`${API_BASE}/goal/user/${userId}`);
    if (!res.success) {
      throw new Error(res.message || "Failed to fetch goals");
    }
    renderGoals(res.data || []);
  } catch (err) {
    console.error("Error loading goals:", err);
  }
}

async function deleteGoal(goalId) {
  if (!confirm("Are you sure you want to delete this goal?")) return;

  try {
    const res = await fetchJson(`${API_BASE}/goal/${goalId}`, {
      method: "DELETE"
    });
    if (!res.success) {
      alert("Failed to delete goal: " + (res.message || "Unknown error"));
    } else {
      await loadGoals();
    }
  } catch (err) {
    console.error("Error deleting goal:", err);
    alert("Error deleting goal: " + err.message);
  }
}

async function handleGoalSubmit(event) {
  event.preventDefault();

  const userId = getLoggedInUserId();
  if (!userId) {
    alert("You must be logged in to create goals.");
    return;
  }

  const nutrientInput = document.getElementById("goal-nutrient");
  const targetInput = document.getElementById("goal-target");
  const startDateInput = document.getElementById("goal-start-date");
  const endDateInput = document.getElementById("goal-end-date");

  if (!nutrientInput || !targetInput || !startDateInput || !endDateInput) {
    alert("Goal form inputs are missing from the page.");
    return;
  }

  const nutrient = nutrientInput.value.trim();
  const target = parseFloat(targetInput.value);
  const startDate = startDateInput.value; // "YYYY-MM-DD"
  const endDate = endDateInput.value;

  if (!nutrient || !Number.isFinite(target) || !startDate || !endDate) {
    alert("Please fill in all goal fields correctly.");
    return;
  }

  const payload = {
    userId: userId,
    nutrient: nutrient,
    startDate: startDate,
    endDate: endDate,
    // The DTO in your backend has both target and targetValue;
    // send both so whichever is used gets a value.
    target: target,
    targetValue: target
  };

  try {
    const res = await fetchJson(`${API_BASE}/goal/create`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });

    if (!res.success) {
      alert("Failed to create goal: " + (res.message || "Unknown error"));
      return;
    }

    // Clear form and reload goals
    event.target.reset();
    await loadGoals();
  } catch (err) {
    console.error("Error creating goal:", err);
    alert("Error creating goal: " + err.message);
  }
}

document.addEventListener("DOMContentLoaded", () => {
  const form = document.getElementById("goalForm");
  if (form) {
    form.addEventListener("submit", handleGoalSubmit);
  }
  loadGoals();
});
