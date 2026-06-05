$(document).ready(function () {
  loadData();
});

// loadData to get data from backend and display in table
function loadData() {
  $.ajax({
    url: "http://localhost:8080/users",
    method: "GET",
    success: function (response) {
      renderTable(response);
    },
    error: function (err) {
      console.log("Error:", err);
    },
  });
}

// CREATE USER
function createUser() {
  $.ajax({
    url: "http://localhost:8080/users/create",
    method: "POST",
    contentType: "application/json",
    data: JSON.stringify({
      nik: $("#nik").val(),
      fullName: $("#fullName").val(),
      gender: $("input[name='gender']:checked").val(),
      birthDate: $("#birthDate").val(),
      address: $("#address").val(),
      country: $("#country").val(),
    }),
    success: function () {
      alert("Berhasil menyimpan data!");
      window.location.href = "index.html";
    },
    error: function (err) {
      console.log("Error:", err);
      alert("Gagal menyimpan data!");
    },
  });
}

// UPDATE USERS
function updateUser(nik, mode) {
  window.location.href = `updateUsers.html?nik=${nik}&mode=${mode}`;
}

// Delete user by NIK
function deleteUser(nik) {
  if (confirm("yakin mau menghapus data", " ", +nik + "?")) {
    $.ajax({
      url: `http://localhost:8080/users/${nik}`,
      method: "DELETE",
      success: function (response) {
        alert("Data berhasil dihapus");
        loadData();
      },
    });
  }
}

function searchData() {
  let nik = $("#nik").val();
  let fullName = $("#fullName").val();

  $.ajax({
    url: "http://localhost:8080/users/search",
    method: "GET",
    data: {
      nik: nik,
      fullName: fullName,
    },
    success: function (response) {
      renderTable(response);
    },
    error: function (err) {
      console.log("Error:", err);
    },
  });
}
