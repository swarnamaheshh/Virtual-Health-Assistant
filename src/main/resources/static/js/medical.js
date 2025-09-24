function getUsername() {
  return localStorage.getItem("username") || "guest";
}

// ✅ Load medical data from backend
async function loadMedicalData() {
  try {
    const username = getUsername();
    const res = await fetch(`http://localhost:8080/medical/all?username=${username}`);
    if (!res.ok) throw new Error("Failed to fetch medical data");

    const data = await res.json();
    if (!data.length) return; // Keep placeholders if no data

    const m = data[0];
    document.getElementById("patientName").textContent = m.patientName || "Swarna A M";
    document.getElementById("reportId").textContent = m.reportId || "MR2025072701";
    document.getElementById("reportDate").textContent = m.date || "July 27, 2025";
    document.getElementById("symptoms").textContent = m.symptoms || "Fever, Cough, Headache";
    document.getElementById("diagnosis").textContent = m.diagnosis || "Mild Viral Infection";
    document.getElementById("prescription").textContent = m.prescription || "Paracetamol 500mg, Cough Syrup";
    document.getElementById("nextCheckup").textContent = m.nextCheckup || "August 2, 2025";
    document.getElementById("doctorNotes").textContent = m.doctorNotes || 
      "Continue medication for 5 days. Ensure proper hydration and rest. Revisit if symptoms persist.";

    // ✅ Display uploaded scans (if any)
    const scanGallery = document.getElementById("scanGallery");
    if (m.uploadedScans && m.uploadedScans.length) {
      scanGallery.innerHTML = m.uploadedScans
        .map((scan, i) => `<img src="${scan}" alt="Scan ${i + 1}" />`)
        .join("");
    }
  } catch (err) {
    console.error("Error loading medical data:", err);
  }
}

// ✅ Preview selected image in Scan 1 slot (before upload)
document.getElementById("scanFiles").addEventListener("change", function (event) {
  const file = event.target.files[0];
  if (!file) return;

  const reader = new FileReader();
  reader.onload = function (e) {
    document.getElementById("scan1Preview").src = e.target.result;
  };
  reader.readAsDataURL(file);
});

// ✅ Handle upload button click
document.getElementById("uploadBtn").addEventListener("click", async function (e) {
  e.preventDefault(); // ⛔ Stop page reload/redirect

  const fileInput = document.getElementById("scanFiles");
  if (!fileInput.files.length) {
    alert("Please select a file to upload.");
    return;
  }

  const formData = new FormData();
  formData.append("file", fileInput.files[0]);
  formData.append("username", getUsername());

  try {
    const res = await fetch("http://localhost:8080/medical/upload", {
      method: "POST",
      body: formData,
    });

    if (res.ok) {
      const uploadedUrl = await res.text(); // ✅ Expect backend returns file URL
      document.getElementById("scan1Preview").src = uploadedUrl; // Show uploaded scan
      alert("Scan uploaded successfully!");
    } else {
      alert("Failed to upload scan.");
    }
  } catch (err) {
    console.error("Upload error:", err);
    alert("Error uploading file.");
  }
});

// ✅ Download & Print functionality
document.getElementById("downloadBtn").addEventListener("click", () => {
  const content = document.querySelector(".report-card").outerHTML;
  const blob = new Blob([content], { type: "text/html" });
  const link = document.createElement("a");
  link.href = URL.createObjectURL(blob);
  link.download = "medical_report.html";
  link.click();
});

document.getElementById("printBtn").addEventListener("click", () => {
  window.print();
});

// ✅ Auto-load medical data on page load
document.addEventListener("DOMContentLoaded", loadMedicalData);
