 const API_BASE = "http://localhost:8081"; // Spring Boot API base URL

    document.addEventListener("DOMContentLoaded", () => {
      const storedUser = JSON.parse(localStorage.getItem("user") || "null");
      if (!storedUser || !storedUser.userId) {
        console.error("No logged-in user found.");
        alert("Please log in first.");
        return;
      }
      const userId = storedUser.userId;

      document.getElementById("goalForm").addEventListener("submit", (e) =>
        handleCreateGoal(e, userId)
      );

      loadUserGoals(userId);
    });

    async function handleCreateGoal(event, userId) {
      event.preventDefault();

      const nutrient = document.getElementById("goalNutrient").value.trim();
      const targetValue = parseFloat(document.getElementById("goalTarget").value);
      const startDate = document.getElementById("goalStart").value;
      const endDate = document.getElementById("goalEnd").value;

      if (!nutrient || isNaN(targetValue)) {
        alert("Please select a nutrient and enter a valid target.");
        return;
      } 

      // Payload matches GoalRequest backend fields
      const payload = {
        userID: userId,
        goalType: "Nutrient",
        nutrient: nutrient,
        target: targetValue,
        startDate: startDate,
        endDate: endDate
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
        event.target.reset();
        loadUserGoals(userId);

      } catch (err) {
        console.error("Error creating goal:", err);
        alert("Error creating goal: " + err.message);
      }
    }

    async function loadUserGoals(userId) {
      const tbody = document.getElementById("goalsTableBody");
      tbody.innerHTML = "<tr><td colspan='6'>Loading...</td></tr>";

      try {
        const res = await fetch(`${API_BASE}/api/goal/user/${userId}`);
        const json = await res.json();

        if (!json.success) throw new Error(json.message || "Failed to fetch goals");

        const goals = json.data || [];
        tbody.innerHTML = "";

        if (!goals.length) {
          tbody.innerHTML = "<tr><td colspan='6'>No goals yet. Create your first goal!</td></tr>";
          return;
        }

        goals.forEach(goal => {
          const tr = document.createElement("tr");
          tr.innerHTML = `
            <td>${goal.goalId}</td>
            <td>${goal.goalType}</td>
            <td>${goal.nutrientName}</td>
            <td>${goal.targetValue}</td>
            <td>${goal.startDate} – ${goal.endDate}</td>
            <td><button type="button" data-goal-id="${goal.goalId}">Delete</button></td>
          `;
          tr.querySelector("button").addEventListener("click", () => deleteGoal(goal.goalId, userId));
          tbody.appendChild(tr);
        });

      } catch (err) {
        console.error("Error loading goals:", err);
        tbody.innerHTML = `<tr><td colspan="6">Error: ${err.message || "Could not load goals."}</td></tr>`;
      }
    }

    async function deleteGoal(goalId, userId) {
      if (!confirm("Delete this goal?")) return;

      try {
        const res = await fetch(`${API_BASE}/api/goal/${goalId}`, { method: "DELETE" });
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