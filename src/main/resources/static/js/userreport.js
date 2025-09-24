// Utility
function getUsername() {
  return localStorage.getItem("username") || "guest";
}

// Load reports from backend
async function loadUserReports() {
  const container = document.getElementById("userReportContent");
  if (!container) return;

  container.innerHTML = "Loading user reports...";

  try {
    const username = getUsername();
    const res = await fetch(`http://localhost:8080/userreport/all?username=${username}`);
    const data = await res.json();

    if (!data.length) {
      container.innerHTML = "<p>No reports found.</p>";
      return;
    }

    container.innerHTML = data.map(r => `
      <div class="card">
        <h3>${r.title || "Untitled Report"}</h3>
        <p>${r.description || "No description"}</p>
        <small>Date: ${r.date || "N/A"}</small>
      </div>
    `).join("");
  } catch (err) {
    console.error(err);
    container.innerHTML = "Failed to load reports.";
  }
}

// Old features
function remindAppointment() {
  alert("Reminder set for your next appointment on 2nd August 2025 at 10:30 AM.");
}

function printReport() {
  window.print();
}

function downloadPDF() {
  const element = document.body;
  html2pdf().from(element).save("UserHealthReport.pdf");
}

function uploadLabReport(event) {
  const file = event.target.files[0];
  if (file) {
    const reportList = document.getElementById("lab-report-list");
    const listItem = document.createElement("li");
    listItem.textContent = file.name;
    reportList.appendChild(listItem);
  }
}

document.getElementById("downloadBtn")?.addEventListener("click", () => {
  alert("Report downloaded successfully!");
});

document.getElementById("printBtn")?.addEventListener("click", () => {
  window.print();
});

document.getElementById("editBtn")?.addEventListener("click", () => {
  alert("Edit profile feature coming soon.");
});

document.getElementById("availabilityForm")?.addEventListener("submit", (e) => {
  e.preventDefault();
  alert("Availability schedule submitted successfully.");
});

// Load reports on page load
loadUserReports();
