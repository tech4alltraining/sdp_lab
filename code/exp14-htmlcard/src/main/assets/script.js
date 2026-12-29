"use strict";

const byId = (id) => document.getElementById(id);

// ---- clock ----
function showTime() {
  byId("clock").textContent = new Date().toLocaleTimeString();
}
showTime();
setInterval(showTime, 1000);          // run showTime again every 1000 ms

// ---- card ----
function ageOn(today, birthText) {
  const [year, month, day] = birthText.split("-").map(Number);
  const birthdayPassed = today.getMonth() + 1 > month
      || (today.getMonth() + 1 === month && today.getDate() >= day);
  return today.getFullYear() - year - (birthdayPassed ? 0 : 1);
}

byId("cardForm").addEventListener("submit", (event) => {
  event.preventDefault();             // stay on this page
  const name = byId("name").value.trim();
  const birth = byId("birth").value;
  const age = birth ? ageOn(new Date(), birth) : -1;

  if (name === "" || age < 0) {
    byId("message").textContent = "Enter your name and a correct date of birth.";
    byId("card").hidden = true;
    return;
  }
  byId("message").textContent = "";
  byId("cardName").textContent = name;
  byId("cardBranch").textContent = byId("branch").value;
  byId("cardAge").textContent = "Age: " + age;
  byId("card").hidden = false;
});

// ---- bridge: JavaScript calls Java ----
byId("send").addEventListener("click", () => {
  if (window.AndroidBridge) {
    AndroidBridge.showCard(byId("cardName").textContent, byId("cardBranch").textContent);
  } else {
    byId("message").textContent = "This button works only inside the app.";
  }
});

// ---- bridge: Java calls this function ----
function setDevice(text) {
  byId("device").textContent = text;
}
