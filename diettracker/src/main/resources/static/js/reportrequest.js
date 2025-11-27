document.addEventListener("DOMContentLoaded", () => {
  const storedUser = JSON.parse(localStorage.getItem("user") || "null");
  if (!storedUser || !storedUser.userId) {
    alert("Please log in first.");
    window.location.href = "Login.html";
    return;
  }
})