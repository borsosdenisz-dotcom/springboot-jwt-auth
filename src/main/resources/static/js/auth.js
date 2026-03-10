// Login
if (document.getElementById("loginForm")) {
  document.getElementById("loginForm").addEventListener("submit", function (e) {
    e.preventDefault();

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    fetch("/api/auth/login", {
      method: "POST",
      headers: {"Content-Type": "application/json"},
      body: JSON.stringify({username, password})
    })
    .then(res => {
      if (!res.ok) throw new Error("Sikertelen bejelentkezés");
      return res.json();
    })
    .then(data => {
      localStorage.setItem("token", data.token);
      window.location.href = "profile.html";
    })
    .catch(err => alert("Hiba: " + err));
  });
}

// Register
if (document.getElementById("registerForm")) {
  document.getElementById("registerForm").addEventListener("submit", function (e) {
    e.preventDefault();

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    fetch("/api/auth/register", {
      method: "POST",
      headers: {"Content-Type": "application/json"},
      body: JSON.stringify({username, password})
    })
    .then(res => {
      if (!res.ok) throw new Error("Sikertelen regisztráció");
      alert("Sikeres regisztráció! Most bejelentkezhetsz.");
      window.location.href = "login.html";
    })
    .catch(err => alert("Hiba: " + err));
  });
}