
document.addEventListener("DOMContentLoaded", () => {
  const storedUser = JSON.parse(localStorage.getItem("user") || "null");
  if (!storedUser || !storedUser.userId) {
    alert("Please log in first.");
    window.location.href = "Login.html";
    return;
  }
})

    const foodInput = document.getElementById("foodInput");
    const gramsInput = document.getElementById("gramsInput");
    const addFoodBtn = document.getElementById("addFood");
    const tableBody = document.querySelector("#foodTable tbody");

    const totalCalories = document.getElementById("totalCalories");
    const totalProtein = document.getElementById("totalProtein");
    const totalCarbs = document.getElementById("totalCarbs");
    const totalFat = document.getElementById("totalFat");
    const totalSugar = document.getElementById("totalSugar");
    const totalPotassium = document.getElementById("totalPotassium");
    const totalFiber = document.getElementById("totalFiber");

    let totals = {
      calories: 0,
      protein: 0,
      carbs: 0,
      fat: 0,
      sugar: 0,
      potassium: 0,
      fiber: 0
    };

    function addRowToTable(foodData) {
      const row = tableBody.insertRow();
      
      row.innerHTML = `
        <td>${foodData.foodName}</td>
        <td>${foodData.calories.toFixed(1)}</td>
        <td>${foodData.protein.toFixed(1)}</td>
        <td>${foodData.carbs.toFixed(1)}</td>
        <td>${foodData.fat.toFixed(1)}</td>
        <td>${foodData.sugar.toFixed(1)}</td>
        <td>${foodData.potassium.toFixed(1)}</td>
        <td>${foodData.fiber.toFixed(1)}</td>
        <td>${foodData.category}</td>
      `;

      // Update totals
      totals.calories += foodData.calories;
      totals.protein += foodData.protein;
      totals.carbs += foodData.carbs;
      totals.fat += foodData.fat;
      totals.sugar += foodData.sugar;
      totals.potassium += foodData.potassium;
      totals.fiber += foodData.fiber;

      updateTotalsDisplay();
    }

    function updateTotalsDisplay() {
      totalCalories.textContent = totals.calories.toFixed(1);
      totalProtein.textContent = totals.protein.toFixed(1);
      totalCarbs.textContent = totals.carbs.toFixed(1);
      totalFat.textContent = totals.fat.toFixed(1);
      totalSugar.textContent = totals.sugar.toFixed(1);
      totalPotassium.textContent = totals.potassium.toFixed(1);
      totalFiber.textContent = totals.fiber.toFixed(1);
    }

    //Authentication of food entry
    addFoodBtn.addEventListener("click", async () => {
      const foodName = foodInput.value.trim().toLowerCase();
      const grams = parseFloat(gramsInput.value);

      if (!foodDB[foodName]) {
        alert("Food not found in database! Try another item.");
        return;
      }
      if (isNaN(grams) || grams <= 0) {
        alert("Please enter a valid weight in grams.");
        return;
      }

      const base = foodDB[foodName];
      const multiplier = grams / 100;

      const categoryInput = document.getElementById("categoryInput").value.trim();
      const category = categoryInput || base.category;

      const foodData = {
        foodName: foodName,
        calories:  base.calories   * multiplier,
        protein:   base.protein    * multiplier,
        carbs:     base.carbs      * multiplier,
        fat:       base.fat        * multiplier,
        sugar:     base.sugar      * multiplier,
        potassium: base.potassium  * multiplier,
        fiber:     base.fiber      * multiplier,
        category: category
      };

      try {
        console.log('Sending food data:', foodData);
        
        /*HTTP request to add food to the database*/
        const response = await fetch('http://localhost:8081/api/foods', {
          method: 'POST',
          headers: { 
            'Content-Type': 'application/json',
            'Accept': 'application/json'
          },
          body: JSON.stringify(foodData)
        });

        console.log('Response status:', response.status);
        console.log('Response headers:', response.headers);

        if (response.ok) {
          const result = await response.json();
          console.log('Response data:', result);
          
          //responsible for appending the table after successful entry
          if (result.success) {
            addRowToTable(foodData);
            
            foodInput.value = "";
            gramsInput.value = "";
            document.getElementById("categoryInput").value = "";
            
            alert('Food item added successfully to database and table!');
          } else {
            alert('Failed to add food item: ' + result.message);
          }
        } else { //error handling if the server isn't running
          const text = await response.text();
          console.error('Error response:', text);
          alert('Server returned error: ' + response.status + ' - ' + text);
        }
      } catch (error) { //request error handling
        console.error('Fetch error:', error);
        alert('Error while adding food item: ' + error.message);
      }
    });