// js/goals.js

const API_BASE = "http://localhost:8081";

document.addEventListener("DOMContentLoaded", () => {
  const storedUser = JSON.parse(localStorage.getItem("user") || "null");
  if (!storedUser || !storedUser.userId) {
    console.error("No logged-in user for goals.");
    return;
  }
  const userId = storedUser.userId;

  const form = document.getElementById("goalForm");
  if (form) {
    form.addEventListener("submit", (e) =>
      handleCreateGoal(e, userId)
    );
  }

  loadUserGoals(userId);
});

async function handleCreateGoal(event, userId) {
  event.preventDefault();

  const nutrientEl = document.getElementById("goalNutrient");
  const targetEl = document.getElementById("goalTarget");
  const startEl = document.getElementById("goalStart");
  const endEl = document.getElementById("goalEnd");

  const nutrient = nutrientEl?.value?.trim();
  const targetValue = parseFloat(targetEl?.value || "0");
  const startDate = startEl?.value || null; // "YYYY-MM-DD"
  const endDate = endEl?.value || null;

  if (!nutrient || isNaN(targetValue)) {
    alert("Please select a nutrient and enter a valid target.");
    return;
  }

  const payload = {
    userId: userId,
    nutrient: nutrient,          // maps to nutrient_name
    startDate: startDate,        // maps to start_date
    endDate: endDate,            // maps to end_date
    targetValue: targetValue     // maps to target_value
  };

  try {
    const res = await fetch(`${API_BASE}/api/goal/create`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });

    const json = await res.json();
    if (!json.success) {
      alert("Failed to create goal: " + (json.message || "Unknown error"));
      return;
    }

    alert("Goal created!");
    // Reset form
    event.target.reset();
    // Reload list
    loadUserGoals(userId);
  } catch (err) {
    console.error("Error creating goal:", err);
    alert("Error creating goal: " + err.message);
  }
}

async function loadUserGoals(userId) {
  const tbody = document.getElementById("goalsTableBody");
  if (!tbody) return;

  tbody.innerHTML = "<tr><td colspan='6'>Loading...</td></tr>";

  try {
    const res = await fetch(`${API_BASE}/api/goal/user/${userId}`);
    const json = await res.json();

    if (!json.success) {
      throw new Error(json.message || "Failed to fetch goals");
    }

    const goals = json.data || [];
    tbody.innerHTML = "";

    if (!goals.length) {
      tbody.innerHTML =
        "<tr><td colspan='6'>No goals yet. Create your first goal!</td></tr>";
      return;
    }

    goals.forEach((goal) => {
      const goalId = goal.goalId ?? goal.goalid;
      const nutrientName = goal.nutrientName ?? goal.nutrient ?? "N/A";
      const goalType = goal.goalType ?? "Nutrient";
      const targetVal = goal.targetValue ?? goal.target ?? 0;
      const start = goal.startDate ?? "";
      const end = goal.endDate ?? "";

      const tr = document.createElement("tr");
      tr.innerHTML = `
        <td>${goalId}</td>
        <td>${goalType}</td>
        <td>${nutrientName}</td>
        <td>${targetVal}</td>
        <td>${start} – ${end}</td>
        <td>
          <button type="button" data-goal-id="${goalId}">Delete</button>
        </td>
      `;
      const btn = tr.querySelector("button");
      btn.addEventListener("click", () => deleteGoal(goalId, userId));
      tbody.appendChild(tr);
    });
  } catch (err) {
    console.error("Error loading goals:", err);
    tbody.innerHTML = `<tr><td colspan="6">Error: ${
      err.message || "Could not load goals."
    }</td></tr>`;
  }
}

async function deleteGoal(goalId, userId) {
  if (!confirm("Delete this goal?")) return;

  try {
    const res = await fetch(`${API_BASE}/api/goal/${goalId}`, {
      method: "DELETE"
    });
    const json = await res.json();

    if (!json.success) {
      alert("Failed to delete goal: " + (json.message || "Unknown error"));
      return;
    }

    alert("Goal deleted.");
    loadUserGoals(userId);
  } catch (err) {
    console.error("Error deleting goal:", err);
    alert("Error deleting goal: " + err.message);
  }
}
