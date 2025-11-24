const API_BASE = "http://localhost:8081";

async function createGoal(event) {
    event.preventDefault();

    const user = JSON.parse(localStorage.getItem("user"));
    if (!user) {
        alert("You must be logged in to create goals.");
        window.location.href = "Login.html";
        return;
    }

    const userId    = user.userId;
    const nutrient  = document.getElementById("nutrient").value;
    const target    = parseFloat(document.getElementById("target").value);
    const startDate = document.getElementById("startDate").value;
    const endDate   = document.getElementById("endDate").value;

    const payload = {
        userId: userId,
        nutrient: nutrient,
        target: target,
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

        if (json.success) {
            alert("Goal created!");
            event.target.reset();
            await loadGoals();
        } else {
            alert("Failed to create goal: " + json.message);
        }
    } catch (err) {
        console.error(err);
        alert("Error while creating goal: " + err.message);
    }
}

async function loadGoals() {
    const user = JSON.parse(localStorage.getItem("user"));
    if (!user) return;

    const userId   = user.userId;
    const container = document.getElementById("goalsList");
    if (!container) return;

    container.innerHTML = "Loading goals...";

    try {
        const res = await fetch(`${API_BASE}/api/goal/user/${userId}`);
        const json = await res.json();

        if (!json.success) {
            container.innerHTML = "Failed to load goals: " + json.message;
            return;
        }

        const goals = json.data || [];
        if (goals.length === 0) {
            container.innerHTML = "<p>No goals yet. Create one above.</p>";
            return;
        }

        container.innerHTML = "";

        goals.forEach(goal => {
            const div = document.createElement("div");
            div.classList.add("goal-item");
            div.innerHTML = `
                <p><strong>${goal.nutrient}</strong> – Target: ${goal.target}</p>
                <p>${goal.startDate} to ${goal.endDate}</p>
                <button data-id="${goal.goalId}" class="delete-goal-btn">Delete</button>
            `;
            container.appendChild(div);
        });

        container.addEventListener("click", async (e) => {
            if (e.target.classList.contains("delete-goal-btn")) {
                const goalId = e.target.getAttribute("data-id");
                await deleteGoal(goalId);
            }
        }, { once: true });

    } catch (err) {
        console.error(err);
        container.innerHTML = "Error loading goals: " + err.message;
    }
}

async function deleteGoal(goalId) {
    if (!confirm("Delete this goal?")) return;

    try {
        const res = await fetch(`${API_BASE}/api/goal/${goalId}`, {
            method: "DELETE"
        });
        const json = await res.json();

        if (json.success) {
            await loadGoals();
        } else {
            alert("Failed to delete goal: " + json.message);
        }
    } catch (err) {
        console.error(err);
        alert("Error deleting goal: " + err.message);
    }
}

document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("goalForm");
    if (form) {
        form.addEventListener("submit", createGoal);
    }
    loadGoals();
});
