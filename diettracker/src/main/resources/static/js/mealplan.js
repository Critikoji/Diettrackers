const API_BASE = "http://localhost:8081";

async function createMealPlan(event) {
    event.preventDefault();

    const user = JSON.parse(localStorage.getItem("user"));
    if (!user) {
        alert("You must be logged in to create meal plans.");
        window.location.href = "Login.html";
        return;
    }

    const userId      = user.userId;
    const planName    = document.getElementById("planName").value.trim();
    const description = document.getElementById("planDescription").value.trim();

    const payload = {
        userId: userId,
        planName: planName,
        description: description
    };

    try {
        const res = await fetch(`${API_BASE}/api/mealplan/create`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });

        const json = await res.json();

        if (json.success) {
            alert("Meal plan created!");
            event.target.reset();
            await loadMealPlans();
        } else {
            alert("Failed to create plan: " + json.message);
        }
    } catch (err) {
        console.error(err);
        alert("Error creating plan: " + err.message);
    }
}

async function loadMealPlans() {
    const user = JSON.parse(localStorage.getItem("user"));
    if (!user) return;

    const userId   = user.userId;
    const container = document.getElementById("mealPlansList");
    if (!container) return;

    container.innerHTML = "Loading meal plans...";

    try {
        const res = await fetch(`${API_BASE}/api/mealplan/user/${userId}`);
        const json = await res.json();

        if (!json.success) {
            container.innerHTML = "Failed to load meal plans: " + json.message;
            return;
        }

        const plans = json.data || [];
        if (plans.length === 0) {
            container.innerHTML = "<p>No meal plans yet.</p>";
            return;
        }

        container.innerHTML = "";

        plans.forEach(plan => {
            const div = document.createElement("div");
            div.classList.add("meal-plan-item");
            div.innerHTML = `
                <p><strong>${plan.planName}</strong></p>
                <p>${plan.description || ""}</p>
                <button data-id="${plan.planId}" class="view-plan-btn">View items</button>
                <button data-id="${plan.planId}" class="delete-plan-btn">Delete</button>
            `;
            container.appendChild(div);
        });

        container.addEventListener("click", async (e) => {
            if (e.target.classList.contains("view-plan-btn")) {
                const planId = e.target.getAttribute("data-id");
                await loadMealItems(planId);
                document.getElementById("planIdForItem").value = planId;
            }
            if (e.target.classList.contains("delete-plan-btn")) {
                const planId = e.target.getAttribute("data-id");
                await deleteMealPlan(planId);
            }
        }, { once: true });

    } catch (err) {
        console.error(err);
        container.innerHTML = "Error loading meal plans: " + err.message;
    }
}

async function deleteMealPlan(planId) {
    if (!confirm("Delete this meal plan and its items?")) return;

    try {
        const res = await fetch(`${API_BASE}/api/mealplan/${planId}`, {
            method: "DELETE"
        });
        const json = await res.json();

        if (json.success) {
            await loadMealPlans();
            const itemsContainer = document.getElementById("mealPlanItems");
            if (itemsContainer) itemsContainer.innerHTML = "";
        } else {
            alert("Failed to delete plan: " + json.message);
        }
    } catch (err) {
        console.error(err);
        alert("Error deleting plan: " + err.message);
    }
}

async function loadMealItems(planId) {
    const container = document.getElementById("mealPlanItems");
    if (!container) return;

    container.innerHTML = "Loading items...";

    try {
        const res = await fetch(`${API_BASE}/api/mealitem/plan/${planId}`);
        const json = await res.json();

        if (!json.success) {
            container.innerHTML = "Failed to load items: " + json.message;
            return;
        }

        const items = json.data || [];
        if (items.length === 0) {
            container.innerHTML = "<p>No items in this plan yet.</p>";
            return;
        }

        container.innerHTML = "";

        items.forEach(item => {
            const div = document.createElement("div");
            div.classList.add("meal-plan-item-row");
            div.innerHTML = `
                <p>Food ID: ${item.foodId} – Qty: ${item.quantity}</p>
                <button data-id="${item.itemId}" class="delete-item-btn">Remove</button>
            `;
            container.appendChild(div);
        });

        container.addEventListener("click", async (e) => {
            if (e.target.classList.contains("delete-item-btn")) {
                const itemId = e.target.getAttribute("data-id");
                await deleteMealItem(itemId, planId);
            }
        }, { once: true });

    } catch (err) {
        console.error(err);
        container.innerHTML = "Error loading items: " + err.message;
    }
}

async function deleteMealItem(itemId, planId) {
    if (!confirm("Remove this item from the plan?")) return;

    try {
        const res = await fetch(`${API_BASE}/api/mealitem/${itemId}`, {
            method: "DELETE"
        });
        const json = await res.json();

        if (json.success) {
            await loadMealItems(planId);
        } else {
            alert("Failed to delete item: " + json.message);
        }
    } catch (err) {
        console.error(err);
        alert("Error deleting item: " + err.message);
    }
}

async function addMealItem(event) {
    event.preventDefault();

    const planId   = parseInt(document.getElementById("planIdForItem").value);
    const foodId   = parseInt(document.getElementById("foodIdForItem").value);
    const quantity = parseFloat(document.getElementById("quantityForItem").value);

    const payload = {
        planId: planId,
        foodId: foodId,
        quantity: quantity
    };

    try {
        const res = await fetch(`${API_BASE}/api/mealitem/add`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });

        const json = await res.json();

        if (json.success) {
            alert("Item added to plan!");
            event.target.reset();
            document.getElementById("planIdForItem").value = planId;
            await loadMealItems(planId);
        } else {
            alert("Failed to add item: " + json.message);
        }
    } catch (err) {
        console.error(err);
        alert("Error adding item: " + err.message);
    }
}

document.addEventListener("DOMContentLoaded", () => {
    const planForm = document.getElementById("mealPlanForm");
    if (planForm) {
        planForm.addEventListener("submit", createMealPlan);
    }

    const itemForm = document.getElementById("mealItemForm");
    if (itemForm) {
        itemForm.addEventListener("submit", addMealItem);
    }

    loadMealPlans();
});
