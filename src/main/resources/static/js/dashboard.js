/* js/dashboard.js */
document.addEventListener("DOMContentLoaded", () => {

  // ---------- Utilities ----------
  const $ = id => document.getElementById(id);
  const escapeHtml = s => {
    if (s === undefined || s === null) return "";
    return String(s)
      .replaceAll("&", "&amp;")
      .replaceAll("<", "&lt;")
      .replaceAll(">", "&gt;")
      .replaceAll('"', "&quot;")
      .replaceAll("'", "&#039;");
  };

  // ---------- Modal Utilities ----------
  function openModal(id) {
    const m = $(id);
    if (!m) return;
    m.style.display = "flex";
  }
  function closeModal(id) {
    const m = $(id);
    if (!m) return;
    m.style.display = "none";
  }
  document.querySelectorAll(".modal").forEach(modal => {
    modal.addEventListener("click", e => {
      if (e.target === modal) modal.style.display = "none";
    });
  });
  document.querySelectorAll(".modal .close").forEach(btn => {
    btn.addEventListener("click", () => {
      const id = btn.getAttribute("data-close");
      if (id) closeModal(id);
    });
  });

  // ESC key closes modals or returns to dashboard
  document.addEventListener("keydown", e => {
    if (e.key === "Escape") {
      const openModalEl = Array.from(document.querySelectorAll(".modal"))
        .find(m => m.style.display === "flex");
      if (openModalEl) { openModalEl.style.display = "none"; return; }
      showDashboard();
    }
  });

  // ---------- Section Navigation ----------
  function openSection(id){
    $("dashboardMain").style.display = "none";
    document.querySelectorAll(".page-section").forEach(s => { s.classList.add("hidden"); s.style.display = "none"; });
    const sec = $(id);
    if(!sec) return;
    sec.classList.remove("hidden");
    sec.style.display = "block";
    window.scrollTo(0,0);

    if(id === "healthReportSection") loadHealthReports();
    if(id === "userReportSection") loadUserReports();
    if(id === "medicalSection") loadMedicalRecords();
    if(id === "doctorSection") loadDoctorList();
  }

  function showDashboard(){
    document.querySelectorAll(".page-section").forEach(s => { s.classList.add("hidden"); s.style.display = "none"; });
    $("dashboardMain").style.display = "block";
    window.scrollTo(0,0);
  }

  // ---------- Card Clicks ----------
  $("healthReportCard")?.addEventListener("click", () => openSection("healthReportSection"));
  $("userReportCard")?.addEventListener("click", () => openSection("userReportSection"));
  $("medicalCard")?.addEventListener("click", () => openSection("medicalSection"));
  $("doctorCard")?.addEventListener("click", () => openSection("doctorSection"));

  $("symptomCard")?.addEventListener("click", () => openModal("symptomModal"));
  $("appointmentCard")?.addEventListener("click", () => { openModal("appointmentModal"); loadAppointmentDoctors(); });
  $("chatbotCard")?.addEventListener("click", () => openModal("chatbotModal"));
  $("profileCard")?.addEventListener("click", () => openModal("profileModal"));

  window.openSection = openSection;
  window.showDashboard = showDashboard;
  window.openModal = openModal;
  window.closeModal = closeModal;

  // ---------- Voice Assistant ----------
  const SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition;
  const recognition = SpeechRecognition ? new SpeechRecognition() : null;

  function speakText(txt){
    try { const u = new SpeechSynthesisUtterance(txt); speechSynthesis.speak(u); } catch {}
  }

  if(recognition){
    recognition.onresult = ev => {
      const command = ev.results[0][0].transcript.toLowerCase();
      if(command.includes("appointment")) openModal("appointmentModal");
      else if(command.includes("symptom")) openModal("symptomModal");
      else if(command.includes("health")) openSection("healthReportSection");
      else if(command.includes("user")) openSection("userReportSection");
      else if(command.includes("medical")) openSection("medicalSection");
      else if(command.includes("doctor")) openSection("doctorSection");
      else speakText("Sorry, I did not understand.");
    };
  }
  window.startListening = function(){ if(!recognition){ speakText("Voice not supported."); return; } recognition.start(); speakText("I'm listening"); };

  // ---------- Symptom Checker ----------
  // js/symptomchecker.js
(function () {
  const $ = id => document.getElementById(id);
  const escapeHtml = s => {
    if (s === undefined || s === null) return "";
    return String(s)
      .replaceAll("&", "&amp;")
      .replaceAll("<", "&lt;")
      .replaceAll(">", "&gt;")
      .replaceAll('"', "&quot;")
      .replaceAll("'", "&#039;");
  };

  const input = $("symptomInput") || $("symptom-input") || $("symptom-input");
  const analyzeBtn = $("analyzeBtn") || $("symptom-check-btn") || $("symptom-check-btn");
  const resultEl = $("symptomResult") || $("symptom-result");

  if (!input || !analyzeBtn || !resultEl) return;

  const STORAGE_KEY = "vhealth_symptom_checks";

  function saveCheck(query, advice) {
    try {
      const arr = JSON.parse(localStorage.getItem(STORAGE_KEY) || "[]");
      arr.push({ query, advice, ts: new Date().toISOString() });
      localStorage.setItem(STORAGE_KEY, JSON.stringify(arr));
    } catch (e) {}
  }

  function analyzeText(text) {
    if (!text || !text.trim()) return "Please describe your symptoms so I can help.";

    const s = text.toLowerCase();

    // Urgent symptoms
    if (s.includes("chest pain") || s.includes("severe chest") || s.includes("difficulty breathing") || s.includes("not breathing") || s.includes("faint") || s.includes("unconscious")) {
      return "⚠️ This may be an emergency. If someone is in immediate danger, call emergency services now.";
    }

    // Breathing difficulty
    if (s.includes("shortness of breath") || s.includes("breathless") || s.includes("difficulty breathing")) {
      return "If you are short of breath or find it hard to breathe, seek immediate medical attention.";
    }

    // Fever + cough cluster
    if (s.includes("fever") && s.includes("cough")) {
      return "Fever with cough may indicate a viral infection (e.g., flu). Rest, fluids, paracetamol if needed, and see a doctor if high fever or breathing difficulty.";
    }

    // Fever alone
    if (s.includes("fever")) {
      return "For fever: stay hydrated, rest, and monitor temperature. If fever is high (>38.5°C) or persistent, consult a doctor.";
    }

    // Headache
    if (s.includes("headache") || s.includes("migraine")) {
      return "For headaches: rest, hydration, and avoid bright/light noise. If sudden/severe or with weakness or vision changes, seek urgent care.";
    }

    // Stomach issues
    if (s.includes("stomach") || s.includes("abdominal") || s.includes("vomit") || s.includes("diarrhea")) {
      return "For stomach symptoms: stay hydrated, eat bland foods, and see a doctor if severe pain, high fever, or persistent vomiting/diarrhea.";
    }

    // Rash
    if (s.includes("rash") || s.includes("hives")) {
      return "Skin rash advice: avoid new products, keep area clean. If spreading rapidly, with breathing problems, or with fever, seek medical help.";
    }

    // Non-specific fallback
    return "Monitor your symptoms. If they worsen, become severe, or do not improve in 24–48 hours, consult a healthcare professional.";
  }

  function setResult(text) {
    resultEl.innerHTML = escapeHtml(text);
    // optional TTS
    try {
      if (window.speechSynthesis && text.length < 300) {
        const u = new SpeechSynthesisUtterance(text);
        window.speechSynthesis.speak(u);
      }
    } catch (e) {}
  }

  analyzeBtn.addEventListener("click", () => {
    const txt = input.value.trim();
    if (!txt) {
      setResult("Please describe your symptoms.");
      return;
    }
    setResult("Analyzing...");
    setTimeout(() => {
      const advice = analyzeText(txt);
      setResult(advice);
      saveCheck(txt, advice);
    }, 300);
  });

})();

  // ---------- Appointment ----------
  async function loadAppointmentDoctors(){
    const sel = $("appointmentDoctorSelect");
    if(!sel) return;
    sel.innerHTML = "<option>Loading...</option>";
    try {
      let res = await fetch("/api/doctors/all");
      if(!res.ok) res = await fetch("/doctor/all");
      const docs = await res.json();
      if(Array.isArray(docs) && docs.length){
        sel.innerHTML = docs.map(d => `<option value="${escapeHtml(d.id)}">${escapeHtml(d.name)} - ${escapeHtml(d.specialization)}</option>`).join("");
      } else sel.innerHTML = "<option>No doctors available</option>";
    } catch { sel.innerHTML = "<option>Error loading doctors</option>"; }
  }

  $("submitAppointmentBtn")?.addEventListener("click", submitAppointment);
  async function submitAppointment(){
    const name = $("userName")?.value?.trim();
    const date = $("date")?.value;
    const doctorId = $("appointmentDoctorSelect")?.value;
    const status = $("appointmentStatus");
    if(!name || !date || !doctorId){ status.innerText = "Please fill all fields."; speakText(status.innerText); return; }
    try {
      const res = await fetch(`/api/appointments/book/${encodeURIComponent(doctorId)}`, { method:"POST", headers:{"Content-Type":"application/json"}, body: JSON.stringify({ patientName: name, appointmentDate: date}) });
      if(!res.ok) throw new Error("booking failed");
      status.innerText = "Appointment booked successfully!"; speakText("Your appointment is booked.");
    } catch { status.innerText = "Failed to book appointment."; speakText("Failed to book appointment."); }
  }
  window.submitAppointment = submitAppointment;
  window.loadAppointmentDoctors = loadAppointmentDoctors;

  // ---------- Chatbot ----------
  // js/chatbot.js
(function () {
  // Utilities
  const $ = id => document.getElementById(id);
  const escapeHtml = s => {
    if (s === undefined || s === null) return "";
    return String(s)
      .replaceAll("&", "&amp;")
      .replaceAll("<", "&lt;")
      .replaceAll(">", "&gt;")
      .replaceAll('"', "&quot;")
      .replaceAll("'", "&#039;");
  };

  // Element resolver (supports multiple ID variants)
  const chatDisplay = $("chatDisplay") || $("chatbot-messages") || $("chatbot-messages");
  const chatInput = $("chatInput") || $("chatbot-input");
  const sendBtn = $("sendChatBtn") || $("chatbot-send");

  if (!chatDisplay || !chatInput || !sendBtn) {
    // No chatbot UI present — nothing to init
    return;
  }

  // Persisted history key
  const STORAGE_KEY = "vhealth_chat_history";

  // Append a message to UI and optionally save to storage
  function appendMessage(who, text, save = true) {
    const p = document.createElement("p");
    p.className = who === "user" ? "chat-user" : "chat-bot";
    p.innerHTML = `<strong>${escapeHtml(who === "user" ? "You" : "V-Health")}:</strong> ${escapeHtml(text)}`;
    chatDisplay.appendChild(p);
    chatDisplay.scrollTop = chatDisplay.scrollHeight;

    if (save) saveMessageToStorage(who, text);
  }

  function saveMessageToStorage(who, text) {
    try {
      const now = new Date().toISOString();
      const arr = JSON.parse(localStorage.getItem(STORAGE_KEY) || "[]");
      arr.push({ who, text, ts: now });
      localStorage.setItem(STORAGE_KEY, JSON.stringify(arr));
    } catch (e) { /* ignore storage errors */ }
  }

  function loadHistory() {
    try {
      const arr = JSON.parse(localStorage.getItem(STORAGE_KEY) || "[]");
      arr.forEach(item => appendMessage(item.who === "user" ? "user" : "bot", item.text, false));
    } catch (e) { /* ignore */ }
  }

  // Basic rule-based response engine
  function ruleResponse(message) {
    if (!message) return "Please type something so I can help you.";

    const m = message.toLowerCase();

    // Emergency keywords (highest priority)
    const urgent = ["chest pain", "severe pain", "shortness of breath", "not breathing", "unconscious", "fainting"];
    if (urgent.some(k => m.includes(k))) {
      return "⚠️ This sounds serious. If someone is in immediate danger or has chest pain / trouble breathing, call emergency services right now.";
    }

    // Direct symptom checks
    if (m.includes("fever") && m.includes("cough")) {
      return "Having fever and cough may indicate a viral infection like flu. Stay hydrated, rest, and if fever > 38.5°C or symptoms worsen, consult a doctor.";
    }
    if (m.includes("fever")) {
      return "For fever: drink fluids, rest, and monitor temperature. Seek medical care if it is very high or persistent.";
    }
    if (m.includes("cough")) {
      return "If cough is mild, rest and fluids often help. If it is severe or you have breathlessness, contact a doctor.";
    }
    if (m.includes("headache")) {
      return "Try resting in a quiet place, stay hydrated, and avoid screens. If headache is sudden/severe, seek medical attention.";
    }
    if (m.includes("stomach") || m.includes("abdomen") || m.includes("stomach pain")) {
      return "For stomach pain, avoid heavy/spicy meals and stay hydrated. If pain is severe or persistent, consult a physician.";
    }

    // Intent-like keywords
    if (m.includes("appointment") || m.includes("book") || m.includes("schedule")) {
      // Suggest opening appointment modal if dashboard provides function
      if (typeof openModal === "function") {
        return "To book an appointment, open the Book Appointment section in your dashboard. (Click the Book Appointment card.)";
      }
      return "To book an appointment, go to the Book Appointment section in the dashboard.";
    }
    if (m.includes("report") || m.includes("health report")) {
      if (typeof openSection === "function") {
        return "You can view your health reports in the Health Reports section of the dashboard.";
      }
      return "You can view your health reports in the Health Reports section of the dashboard.";
    }
    if (m.includes("doctor") || m.includes("specialist")) {
      return "Use the Doctors section to see available doctors and their specializations. You can then book an appointment.";
    }
    if (m.includes("symptom")) {
      return "Use the Symptom Checker (Symptom Checker card) to describe your symptoms and get advice.";
    }
    if (m.includes("hi") || m.includes("hello") || m.includes("hey") || m.includes("hy")) {
      return "Hi! 👋 I'm V-Health. I can help with basic health advice, appointments and where to find reports. How can I help?";
    }

    // Helpful fallback suggestions
    const common = [
      "If you want to check symptoms, type them or open the Symptom Checker.",
      "Ask about appointments, reports, or doctors.",
      "For emergencies, call your local emergency number immediately."
    ];
    // pick one fallback based on message length for variety
    return common[Math.min(message.length % common.length, common.length - 1)];
  }

  // Send handler
  function sendHandler(e) {
    if (e && e.preventDefault) e.preventDefault();
    const text = chatInput.value.trim();
    if (!text) return;
    appendMessage("user", text);
    chatInput.value = "";

    // compute and show bot reply (simulate delay)
    setTimeout(() => {
      const reply = ruleResponse(text);
      appendMessage("bot", reply);
      try { // optional speech if available
        if (window.speechSynthesis && reply && reply.length < 300) {
          const u = new SpeechSynthesisUtterance(reply);
          window.speechSynthesis.speak(u);
        }
      } catch (err) { /* ignore TTS errors */ }
    }, 300);
  }

  // Attach listeners (prevent accidental multiple bindings)
  sendBtn.removeAttribute("disabled");
  sendBtn.addEventListener("click", sendHandler);
  chatInput.addEventListener("keydown", function (ev) {
    if (ev.key === "Enter") sendHandler(ev);
  });

  // Load previous chat
  loadHistory();
})();


  // ---------- Profile ----------
  $("openProfileBtn")?.addEventListener("click", async () => {
    openModal("profileModal");
    $("profileStatus").textContent = "";
    const email = resolveCurrentEmail();
    if(!email){ $("profileStatus").innerText="No email found"; return; }
    try {
      const res = await fetch(`/api/profile/${encodeURIComponent(email)}`);
      const user = await res.json();
      $("profileName").value = user.name || "";
      $("profileEmail").value = user.email || "";
      $("profilePassword").value = "";
    } catch { $("profileStatus").innerText="Error loading profile."; }
  });

  $("saveProfileBtn")?.addEventListener("click", updateProfile);
  async function updateProfile(){
    const name = $("profileName")?.value?.trim();
    const email = $("profileEmail")?.value?.trim();
    const pw = $("profilePassword")?.value?.trim();
    const status = $("profileStatus");
    if(!name || !email){ status.innerText="Name and email required."; return; }
    try {
      const res = await fetch("/api/profile/update",{method:"PUT", headers:{"Content-Type":"application/json"}, body:JSON.stringify({name,email,password:pw})});
      const updated = await res.json();
      $("profileNameText").innerText = updated.name || name;
      $("profileEmailText").innerText = updated.email || email;
      status.innerText = "Profile updated successfully!"; $("profilePassword").value="";
    } catch { status.innerText = "Error updating profile."; }
  }
  window.updateProfile = updateProfile;

  // ---------- Section Loaders ----------
  async function loadHealthReports(){
  const container = $("healthReportContent");
  if(!container) return;
  try {
    const res = await fetch("healthreport.html"); // fetch static HTML
    if(!res.ok) throw new Error("Cannot load HTML");
    container.innerHTML = await res.text();
  } catch (err) {
    container.innerHTML = "<p>Error loading health report page.</p>";
    console.error(err);
  }
}

// -------------------- Load Health Report --------------------
async function loadHealthReports() {
  const container = document.getElementById("healthReportContent");
  if (!container) return;
  try {
    const res = await fetch("healthreport.html"); // fetch static HTML
    if (!res.ok) throw new Error("Cannot load HTML");
    container.innerHTML = await res.text();
  } catch (err) {
    container.innerHTML = "<p>Error loading health report page.</p>";
    console.error(err);
  }
}

// -------------------- Load User Page --------------------
async function loadUserReports(){
  const container =  document.getElementById("userReportContent");
  if(!container) return;
  try {
    const res = await fetch("userreport.html"); // fetch static HTML
    if(!res.ok) throw new Error("Cannot load HTML");
    container.innerHTML = await res.text();
  } catch (err) {
    container.innerHTML = "<p>Error loading user report page.</p>";
    console.error(err);
  }
}

// -------------------- Load Medical Page --------------------
async function loadMedicalRecords(){
  const container =  document.getElementById("medicalReportContent");
  if(!container) return;
  try {
    const res = await fetch("medical.html"); // fetch static HTML
    if(!res.ok) throw new Error("Cannot load HTML");
    container.innerHTML = await res.text();
  } catch (err) {
    container.innerHTML = "<p>Error loading medical report page.</p>";
    console.error(err);
  }
}

// -------------------- Load Doctor Page --------------------
async function loadDoctorList() {
  const container = document.getElementById("doctorList"); // must match HTML
  if (!container) return;
  
  try {
    const res = await fetch("doctor.html"); // must be the correct path
    if (!res.ok) throw new Error("Cannot load doctor.html");
    container.innerHTML = await res.text();
  } catch (err) {
    container.innerHTML = "<p>Error loading doctor page.</p>";
    console.error(err);
  }
}



  window.loadHealthReports = loadHealthReports;
  window.loadUserReports = loadUserReports;
  window.loadMedicalRecords = loadMedicalRecords;
  window.loadDoctorList = loadDoctorList;

  // ---------- Initial State ----------
  showDashboard();

});
