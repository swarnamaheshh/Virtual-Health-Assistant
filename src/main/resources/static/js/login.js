function showForm(formId) {
  const forms = document.querySelectorAll('.form-section');
  const buttons = document.querySelectorAll('.tabs button');

  forms.forEach(form => form.classList.remove('active'));
  document.getElementById(formId + 'Form').classList.add('active');

  buttons.forEach(btn => btn.classList.remove('active'));
  if(event) event.target.classList.add('active');
}

document.addEventListener("DOMContentLoaded", () => {
  // ---------- LOGIN ----------
  document.getElementById("loginForm").addEventListener("submit", function (e) {
    e.preventDefault();

    const email = this.querySelector('input[type="email"]').value;
    const password = this.querySelector('input[type="password"]').value;
    const role = this.querySelector('input[name="role"]:checked').value; // user/admin

    fetch("http://localhost:8080/api/auth/login", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ email, password })
    })
    .then(res => res.text())
    .then(data => {
      if(data === "Login successful!") {
        alert(data);

        // Store session info (optional)
        localStorage.setItem("userEmail", email);
        localStorage.setItem("userRole", role);

        // Redirect to respective dashboard
        if(role === "user") {
          window.location.href = "dashboard.html";
        } else if(role === "admin") {
          window.location.href = "adminpanel.html";
        }
      } else {
        alert(data); // Invalid credentials
      }
    })
    .catch(err => console.error(err));
  });

  // ---------- SIGNUP ----------
  document.getElementById("signupForm").addEventListener("submit", function (e) {
    e.preventDefault();

    const username = this.querySelector('input[type="text"]').value;
    const email = this.querySelector('input[type="email"]').value;
    const password = this.querySelectorAll('input[type="password"]')[0].value;
    const confirmPassword = this.querySelectorAll('input[type="password"]')[1].value;

    if(password !== confirmPassword) {
      alert("Passwords do not match!");
      return;
    }

    fetch("http://localhost:8080/api/auth/register", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ username, email, password })
    })
    .then(res => res.text())
    .then(data => {
      alert(data); // Signup successful
      showForm("login"); // Switch to login form
    })
    .catch(err => console.error(err));
  });

  // ---------- FORGOT PASSWORD ----------
  document.getElementById("forgotForm").addEventListener("submit", function (e) {
    e.preventDefault();
    alert("Password reset link sent!");
    showForm("login");
  });
});
console.log("Full response from backend:", data);
alert("Response: " + JSON.stringify(data));
