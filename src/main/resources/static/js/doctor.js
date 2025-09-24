// Utility
function getUsername() {
  return localStorage.getItem("username") || "guest";
}

// Load doctors from backend
async function loadDoctors() {
  const container = document.getElementById("doctorContent");
  if (!container) return;

  container.innerHTML = "Loading doctors...";

  try {
    const username = getUsername();
    const res = await fetch(`http://localhost:8080/api/doctors/all?username=${username}`);
    const data = await res.json();

    if (!data.length) {
      container.innerHTML = "<p>No doctors found.</p>";
      return;
    }

    container.innerHTML = data.map(d => `
      <div class="card">
        <h3>Dr. ${d.name}</h3>
        <p>Specialization: ${d.specialization}</p>
        <p>Hospital: ${d.hospital}</p>
      </div>
    `).join("");
  } catch (err) {
    console.error(err);
    container.innerHTML = "Failed to load doctors.";
  }
}

// Example extra: booking alert
function bookDoctor(name) {
  alert(`Appointment booking feature with Dr. ${name} coming soon!`);
}

loadDoctors();
