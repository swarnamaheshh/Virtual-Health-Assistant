// ================== Search Functionality ==================
document.getElementById("searchInput").addEventListener("keyup", function () {
    const query = this.value.toLowerCase();
    const rows = document.querySelectorAll("#reportBody tr");

    rows.forEach(row => {
        const cells = row.getElementsByTagName("td");
        let found = false;

        for (let i = 0; i < cells.length; i++) {
            if (cells[i].textContent.toLowerCase().includes(query)) {
                found = true;
                break;
            }
        }

        row.style.display = found ? "" : "none";
    });
});

// ================== Export to Excel ==================
function exportTableToExcel(tableID, filename = '') {
    const table = document.getElementById(tableID);
    const wb = XLSX.utils.table_to_book(table, { sheet: "Sheet1" });
    XLSX.writeFile(wb, filename || 'HealthReports.xlsx');
}

// ================== Download PDF ==================
function downloadPDF() {
    const element = document.querySelector(".report-table");
    html2pdf().from(element).save("HealthReports.pdf");
}

// ================== Load Health Reports ==================
async function loadHealthReports() {
    const container = document.getElementById("healthReportContent");
    if (!container) return;

    container.innerHTML = "Loading health reports...";

    try {
        // Get username from localStorage or session
        const username = localStorage.getItem("username") || "guest";

        // Fetch from backend with username param
        const res = await fetch(`http://localhost:8080/api/healthreports?username=${username}`);
        const data = await res.json();

        // Render reports as cards
        container.innerHTML = data.map(report => `
            <div class="card">
                <h3>${report.patientName || report.title}</h3>
                <p>Type: ${report.reportType || report.description}</p>
                <p>Date: ${new Date(report.reportDate || report.date).toLocaleDateString()}</p>
                <p>Status: ${report.status || "N/A"}</p>
            </div>
        `).join("");

    } catch (err) {
        container.innerHTML = "Failed to load health reports";
        console.error(err);
    }
}

// ================== Initialize ==================
loadHealthReports();
