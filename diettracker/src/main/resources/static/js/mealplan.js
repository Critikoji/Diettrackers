// js/mealplan.js

const API_BASE = "http://localhost:8081";

document.addEventListener("DOMContentLoaded", () => {
  const storedUser = JSON.parse(localStorage.getItem("user") || "null");
  if (!storedUser || !storedUser.userId) {
    console.error("No logged-in user for meal plans.");
    return;
  }
  const userId = storedUser.userId;

  const form = document.getElementById("mealPlanForm");
  if (form) {
    form.addEventListener("submit", (e) =>
      handleCreateMealPlan(e, userId)
    );
  }

  loadUserMealPlans(userId);
});

async function handleCreateMealPlan(event, userId) {
  event.preventDefault();

  const nameEl = document.getElementById("planName");
  const descEl = document.getElementById("planDescription");

  const planName = nameEl?.value?.trim();
  const description = descEl?.value?.trim() || "";

  if (!planName) {
    alert("Please enter a plan name.");
    return;
  }

  const payload = {
    userId: userId,
    planName: planName,
    description: description
    // totalCalories is handled by backend / DB if needed
  };

  try {
    const res = await fetch(`${API_BASE}/api/mealplan/create`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });
    const json = await res.json();

    if (!json.success) {
      alert("Failed to create meal plan: " + (json.message || "Unknown error"));
      return;
    }

    alert("Meal plan created.");
    event.target.reset();
    loadUserMealPlans(userId);
  } catch (err) {
    console.error("Error creating meal plan:", err);
    alert("Error creating meal plan: " + err.message);
  }
}

async function loadUserMealPlans(userId) {
  const container = document.getElementById("mealPlansContainer");
  if (!container) return;

  container.innerHTML = "<p>Loading meal plans...</p>";

  try {
    const res = await fetch(`${API_BASE}/api/mealplan/user/${userId}`);
    const json = await res.json();

    if (!json.success) {
      throw new Error(json.message || "Failed to fetch meal plans");
    }

    const plans = json.data || [];
    if (!plans.length) {
      container.innerHTML =
        "<p>No meal plans yet. Create one using the form above.</p>";
      return;
    }

    // Load all foods once for name/macros lookup
    const foodsRes = await fetch(`${API_BASE}/api/food/all`);
    const foodsJson = await foodsRes.json();
    const foods = foodsJson.success ? foodsJson.data || [] : [];
    const foodMap = new Map();
    foods.forEach((f) => {
      const id = f.foodId ?? f.foodid;
      if (id != null) foodMap.set(id, f);
    });

    container.innerHTML = "";
    for (const plan of plans) {
      const planId = plan.planId ?? plan.planid;
      const planName = plan.planName ?? plan.plan_name ?? "Unnamed plan";
      const description = plan.description ?? "";
      const totalCalories = plan.totalCalories ?? plan.total_calories ?? null;

      const card = document.createElement("div");
      card.className = "meal-plan-card";
      card.innerHTML = `
        <h3>${planName}</h3>
        <p>${description || "<em>No description</em>"}</p>
        <p><strong>Total calories:</strong> ${
          totalCalories != null ? totalCalories.toFixed(1) : "N/A"
        }</p>

        <div class="meal-plan-items" id="plan-items-${planId}">
          <p>Loading items...</p>
        </div>

        <form class="add-item-form" data-plan-id="${planId}">
          <h4>Add food to plan</h4>
          <label>
            Food ID:
            <input type="number" name="foodId" min="1" required>
          </label>
          <label>
            Quantity:
            <input type="number" name="quantity" step="0.1" min="0.1" required>
          </label>
          <button type="submit">Add item</button>
        </form>

        <button type="button" class="delete-plan-btn" data-plan-id="${planId}">
          Delete plan
        </button>
      `;

      // Attach add-item handler
      const addItemForm = card.querySelector(".add-item-form");
      addItemForm.addEventListener("submit", (e) =>
        handleAddMealItem(e, planId)
      );

      // Attach delete button handler
      const deleteBtn = card.querySelector(".delete-plan-btn");
      deleteBtn.addEventListener("click", () => deleteMealPlan(planId, userId));

      container.appendChild(card);

      // Load items for this plan (after card added so container exists)
      loadMealItemsForPlan(planId, foodMap);
    }
  } catch (err) {
    console.error("Error loading meal plans:", err);
    container.innerHTML = `<p>Error: ${
      err.message || "Could not load meal plans."
    }</p>`;
  }
}

async function loadMealItemsForPlan(planId, foodMap) {
  const itemsDiv = document.getElementById(`plan-items-${planId}`);
  if (!itemsDiv) return;

  itemsDiv.innerHTML = "<p>Loading items...</p>";

  try {
    const res = await fetch(`${API_BASE}/api/mealitem/plan/${planId}`);
    const json = await res.json();

    if (!json.success) {
      throw new Error(json.message || "Failed to fetch meal items");
    }

    const items = json.data || [];
    if (!items.length) {
      itemsDiv.innerHTML = "<p>No items in this plan yet.</p>";
      return;
    }

    const list = document.createElement("ul");

    items.forEach((item) => {
      const mealItemId = item.mealItemId ?? item.meal_item_id;
      const foodId = item.foodId ?? item.foodid;
      const quantity = item.quantity ?? 1;

      const food = foodMap.get(foodId);
      const name = food
        ? food.foodName ?? food.foodname ?? `Food #${foodId}`
        : `Food #${foodId}`;

      const li = document.createElement("li");
      li.innerHTML = `
        ${name} (x${quantity})
        <button type="button" data-item-id="${mealItemId}">Remove</button>
      `;

      const btn = li.querySelector("button");
      btn.addEventListener("click", () =>
        deleteMealItem(mealItemId, planId, foodMap)
      );

      list.appendChild(li);
    });

    itemsDiv.innerHTML = "";
    itemsDiv.appendChild(list);
  } catch (err) {
    console.error("Error loading meal items:", err);
    itemsDiv.innerHTML = `<p>Error: ${
      err.message || "Could not load meal items."
    }</p>`;
  }
}

async function handleAddMealItem(event, planId) {
  event.preventDefault();

  const form = event.target;
  const foodIdVal = form.foodId.value;
  const quantityVal = form.quantity.value;

  const foodId = parseInt(foodIdVal, 10);
  const quantity = parseFloat(quantityVal);

  if (!foodId || isNaN(quantity) || quantity <= 0) {
    alert("Please enter a valid food id and quantity.");
    return;
  }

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

    if (!json.success) {
      alert("Failed to add item: " + (json.message || "Unknown error"));
      return;
    }

    alert("Item added.");
    form.reset();

    // Reload items for the plan
    // Re-use a minimal foods map: reload foods quickly to keep fresh
    const foodsRes = await fetch(`${API_BASE}/api/food/all`);
    const foodsJson = await foodsRes.json();
    const foods = foodsJson.success ? foodsJson.data || [] : [];
    const foodMap = new Map();
    foods.forEach((f) => {
      const id = f.foodId ?? f.foodid;
      if (id != null) foodMap.set(id, f);
    });

    loadMealItemsForPlan(planId, foodMap);
  } catch (err) {
    console.error("Error adding meal item:", err);
    alert("Error adding item: " + err.message);
  }
}

async function deleteMealPlan(planId, userId) {
  if (!confirm("Delete this meal plan (and all its items)?")) return;

  try {
    const res = await fetch(`${API_BASE}/api/mealplan/${planId}`, {
      method: "DELETE"
    });
    const json = await res.json();

    if (!json.success) {
      alert("Failed to delete plan: " + (json.message || "Unknown error"));
      return;
    }

    alert("Meal plan deleted.");
    loadUserMealPlans(userId);
  } catch (err) {
    console.error("Error deleting meal plan:", err);
    alert("Error: " + err.message);
  }
}

async function deleteMealItem(mealItemId, planId, foodMap) {
  if (!confirm("Remove this item from the plan?")) return;

  try {
    const res = await fetch(`${API_BASE}/api/mealitem/${mealItemId}`, {
      method: "DELETE"
    });
    const json = await res.json();

    if (!json.success) {
      alert("Failed to delete item: " + (json.message || "Unknown error"));
      return;
    }

    alert("Item removed.");

    // Reload the items for this plan
    loadMealItemsForPlan(planId, foodMap);
  } catch (err) {
    console.error("Error deleting meal item:", err);
    alert("Error: " + err.message);
  }
}
