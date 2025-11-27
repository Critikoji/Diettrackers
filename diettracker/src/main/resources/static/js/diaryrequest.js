 const API_BASE = "http://localhost:8081";

document.addEventListener("DOMContentLoaded", () => {
  const storedUser = JSON.parse(localStorage.getItem("user") || "null");
  if (!storedUser || !storedUser.userId) {
    alert("Please log in first.");
    window.location.href = "Login.html";
    return;
  }
  const userId = storedUser.userId;

  
  const form = document.getElementById("diaryForm");
  form.addEventListener("submit", (e) => handleAddEntry(e, userId));

  
  loadDiaryEntries(userId);
});

async function handleAddEntry(event, userId) {
  event.preventDefault();

  const entryName = document.getElementById("foodName").value.trim();
  const mealType = document.getElementById("mealType").value;
  const quantity = parseFloat(document.getElementById("quantity").value);
  const entryDate = document.getElementById("entryDate").value;

  if (!entryName || !mealType || isNaN(quantity) || !entryDate) {
    alert("Please fill all fields correctly.");
    return;
  }

  const payload = {
    userId: userId,
    entryName: entryName,
    mealType: mealType,
    quantity: quantity,
    entryDate: entryDate
  };

  try {
    const res = await fetch(`${API_BASE}/api/diaryentry/add`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });
    const json = await res.json();

    if (!json.success) {
      alert("Failed to add entry: " + (json.message || "Unknown error"));
      return;
    }

    alert("Food created!");
    event.target.reset();
    appendEntryToTable(json.data, userId);

  } catch (err) {
    console.error("Error adding entry:", err);
    alert("Error adding entry: " + err.message);
  }
}

async function loadDiaryEntries(userId) {
  const tbody = document.querySelector("#diaryTable tbody");
  tbody.innerHTML = "<tr><td colspan='5'>Loading...</td></tr>";

  try {
    const res = await fetch(`${API_BASE}/api/diaryentry/user/${userId}`);
    const json = await res.json();

    if (!json.success) throw new Error(json.message || "Failed to fetch entries");

    const entries = json.data || [];
    tbody.innerHTML = "";

    if (!entries.length) {
      tbody.innerHTML = "<tr><td colspan='5'>No entries yet.</td></tr>";
      return;
    }

    entries.forEach((entry) => {
      const tr = document.createElement("tr");
      tr.innerHTML = `
        <td>${entry.entryName}</td>
        <td>${entry.mealType}</td>
        <td>${entry.quantity}</td>
        <td>${entry.entryDate}</td>
        <td><button class="delete-btn">Delete</button></td>
      `;
      tr.querySelector(".delete-btn").addEventListener("click", () => deleteDiaryEntry(entry.entryId, userId));
      tbody.appendChild(tr);
    });

  } catch (err) {
    console.error("Error loading entries:", err);
    tbody.innerHTML = `<tr><td colspan="5">Error: ${err.message}</td></tr>`;
  }
}

function appendEntryToTable(entry, userId) {
  const tbody = document.querySelector("#diaryTable tbody");

  // If the table is showing "No entries yet.", "Loading foods...", or "Loading...", clear it
  if (tbody.innerHTML.includes("No entries yet.") || tbody.innerHTML.includes("Loading foods...") || tbody.innerHTML.includes("Loading...")) {
    tbody.innerHTML = "";
  }

//creates a new row with entries
  const tr = document.createElement("tr");
  tr.innerHTML = `
    <td>${entry.entryName}</td>
    <td>${entry.mealType}</td>
    <td>${entry.quantity}</td>
    <td>${entry.entryDate}</td>
    <td><button class="delete-btn">Delete</button></td>
  `;

  // Add delete event listener
  tr.querySelector(".delete-btn").addEventListener("click", () => deleteDiaryEntry(entry.entryId, userId));

  // Insert at the top
  tbody.insertBefore(tr, tbody.firstChild);
}

async function deleteDiaryEntry(entryId, userId) {
  if (!confirm("Are you sure you want to delete this entry?")) return;

  try {
    const res = await fetch(`${API_BASE}/api/diaryentry/${entryId}`, { method: "DELETE" });
    const json = await res.json();

    if (!json.success) {
      alert("Failed to delete entry: " + (json.message || "Unknown error"));
      return;
    }

    loadDiaryEntries(userId);

  } catch (err) {
    console.error("Error deleting entry:", err);
    alert("Error deleting entry: " + err.message);
  }
}