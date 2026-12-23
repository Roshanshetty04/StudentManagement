/* =====================================================
   Student Management - front-end logic (servlet version)
   Every action calls a Java servlet in the same web app:
     POST signup   POST login    POST forgot   GET profile
     POST update   POST delete   POST logout
     GET students  POST students (admin only)
   The student is remembered by the server session (cookie).
   ===================================================== */

const ADMIN_SID = 1; // same rule as the Java code: sid == 1 is admin

/* ---------- talk to a servlet ---------- */
async function api(url, data) {
  const options = { method: data ? "POST" : "GET" };
  if (data) {
    options.headers = { "Content-Type": "application/x-www-form-urlencoded" };
    options.body = new URLSearchParams(data);
  }
  let json;
  let status = 0;
  let res;
  try {
    res = await fetch(url, options);
    status = res.status;
  } catch (e) {
    return { ok: false, status: 0, message: "Cannot reach the server. Is Tomcat running?" };
  }
  try {
    json = await res.json();
  } catch (e) {
    const text = status === 404
      ? "Page not found (404): the servlet for '" + url + "' is not deployed. Redeploy the project."
      : "Unexpected reply from the server (HTTP " + status + "). An old servlet may still be deployed - remove the old Singup/login/forgot/admin classes and redeploy.";
    return { ok: false, status: status, message: text };
  }
  json.status = status;
  return json;
}

/* ---------- small helpers ---------- */
const $ = id => document.getElementById(id);

function showMsg(text, type) {
  const el = $("msg");
  if (!el) return;
  el.textContent = text;
  el.className = "msg show " + type;
}
function isPhone(v) {
  return /^\d{7,15}$/.test(v);
}

// returns the logged-in student, or sends the visitor to the login page
async function requireLogin() {
  const r = await api("profile");
  if (!r.ok) {
    window.location.replace("index.html");
    return null;
  }
  return r.student;
}

async function logout() {
  await api("logout", {});
  window.location.href = "index.html";
}

/* ---------- pages ---------- */
const pages = {

  async login() {
    // already logged in? go to the right page
    const r = await api("profile");
    if (r.ok) {
      window.location.replace(r.student.sid === ADMIN_SID ? "admin.html" : "profile.html");
      return;
    }

    $("login-form").addEventListener("submit", async e => {
      e.preventDefault();
      const phno = $("phone").value.trim();
      const password = $("password").value;

      if (!isPhone(phno) || !password) {
        showMsg("Enter your phone number and password.", "error");
        return;
      }
      const res = await api("login", { phno: phno, password: password });
      if (!res.ok) {
        showMsg(res.message, "error");
        return;
      }
      // admin (sid 1) gets the special page
      window.location.href = res.admin ? "admin.html" : "profile.html";
    });
  },

  signup() {
    $("signup-form").addEventListener("submit", async e => {
      e.preventDefault();
      const data = {
        sname: $("sname").value.trim(),
        phno: $("phone").value.trim(),
        email: $("email").value.trim(),
        branch: $("branch").value.trim(),
        location: $("location").value.trim(),
        password: $("password").value,
        confirm: $("confirm").value
      };

      if (!data.sname || !data.phno || !data.email || !data.branch || !data.location || !data.password) {
        showMsg("Fill in every field.", "error");
        return;
      }
      if (!isPhone(data.phno)) {
        showMsg("Phone number must contain digits only (7 to 15).", "error");
        return;
      }
      if (data.password !== data.confirm) {
        showMsg("Passwords do not match.", "error");
        return;
      }

      const res = await api("signup", data);
      if (res.ok) {
        showMsg("Signup successful. Taking you to the login page...", "ok");
        setTimeout(() => { window.location.href = "index.html"; }, 1200);
      } else {
        showMsg(res.message, "error");
      }
    });
  },

  forgot() {
    $("forgot-form").addEventListener("submit", async e => {
      e.preventDefault();
      const res = await api("forgot", {
        email: $("email").value.trim(),
        phno: $("phone").value.trim()
      });
      if (res.ok) {
        showMsg("Your password is: " + res.password, "ok");
      } else {
        showMsg(res.message, "error");
      }
    });
  },

  async profile() {
    let s = await requireLogin();
    if (!s) return;

    $("logout").addEventListener("click", logout);
    if (s.sid === ADMIN_SID) $("admin-link").hidden = false;

    function render() {
      $("welcome").textContent = "Welcome " + s.sname;
      $("v-sid").textContent = s.sid;
      $("v-sname").textContent = s.sname;
      $("v-phone").textContent = s.phone;
      $("v-email").textContent = s.email;
      $("v-branch").textContent = s.branch;
      $("v-location").textContent = s.location;
      $("sname").value = s.sname;
      $("branch").value = s.branch;
      $("location").value = s.location;
    }
    render();

    $("update-form").addEventListener("submit", async e => {
      e.preventDefault();
      const data = {
        sname: $("sname").value.trim(),
        branch: $("branch").value.trim(),
        location: $("location").value.trim()
      };
      if (!data.sname || !data.branch || !data.location) {
        showMsg("Name, branch and location cannot be empty.", "error");
        return;
      }
      const res = await api("update", data);
      if (res.ok) {
        s = res.student;
        render();
        showMsg("Update successful.", "ok");
      } else {
        showMsg(res.message, "error");
      }
    });

    // delete with confirmation (like the Y / N prompt in Delete.java)
    $("delete-btn").addEventListener("click", () => {
      $("delete-confirm").hidden = false;
      $("delete-start").hidden = true;
    });
    $("delete-no").addEventListener("click", () => {
      $("delete-confirm").hidden = true;
      $("delete-start").hidden = false;
    });
    $("delete-yes").addEventListener("click", async () => {
      const res = await api("delete", {});
      if (res.ok) {
        window.location.href = "index.html";
      } else {
        showMsg(res.message, "error");
      }
    });
  },

  async admin() {
    const s = await requireLogin();
    if (!s) return;
    // only sid 1 may open this page
    if (s.sid !== ADMIN_SID) {
      window.location.replace("profile.html");
      return;
    }

    $("logout").addEventListener("click", logout);

    function cell(text) {
      const td = document.createElement("td");
      td.textContent = text;
      return td;
    }

    async function render() {
      const res = await api("students");
      if (!res.ok) {
        showMsg(res.message, "error");
        return;
      }
      const list = res.students;
      const tbody = $("rows");
      tbody.innerHTML = "";

      $("count").textContent = list.length === 1 ? "1 student registered" : list.length + " students registered";
      $("empty").hidden = list.length > 0;

      list.forEach(st => {
        const tr = document.createElement("tr");
        tr.appendChild(cell(st.sid));
        tr.appendChild(cell(st.sname));
        tr.appendChild(cell(st.phone));
        tr.appendChild(cell(st.email));
        tr.appendChild(cell(st.branch));
        tr.appendChild(cell(st.location));

        const td = document.createElement("td");
        const btn = document.createElement("button");
        btn.type = "button";
        btn.className = "btn btn-danger btn-small";
        btn.textContent = "Delete";
        btn.addEventListener("click", async () => {
          if (window.confirm("Delete " + st.sname + "? This cannot be undone.")) {
            const del = await api("students", { sid: st.sid });
            if (del.ok) {
              showMsg(st.sname + " was deleted.", "ok");
              render();
            } else {
              showMsg(del.message, "error");
            }
          }
        });
        td.appendChild(btn);
        tr.appendChild(td);

        tbody.appendChild(tr);
      });
    }
    render();
  }
};

document.addEventListener("DOMContentLoaded", () => {
  const page = document.body.dataset.page;
  if (pages[page]) pages[page]();
});
