$(document).ready(function () {
  let params = new URLSearchParams(window.location.search);
  let nik = params.get("nik");
  let mode = params.get("mode");

  $.ajax({
    url: `http://localhost:8080/users/${nik}`,
    method: "GET",
    success: function (response) {
      $("#nik").val(response.nik);
      $("#fullName").val(response.fullName);
      $("#birthDate").val(response.birthDate.split("T")[0]);
      $("#address").val(response.address);
      $("#country").val(response.country);
      $(`input[name='gender'][value='${response.gender}']`).prop("checked", true);

      if (mode === "detail") {
        $("input, textarea, select").prop("disabled", true);

        $("#updateButton").hide();

        $("#formTitle").text("Detail User");
        $("#title").text("Detail User");
      } else if (mode === "update") {
        $("#nik").prop("readonly", true);

        $("#updateButton").show();

        $("#formTitle").text("Update User");
        $("#title").text("Update User");
      }
    },
  });

  $("#updateButton").click(function () {
    if (mode === "update") {
      $.ajax({
        url: `http://localhost:8080/users/update/${nik}`,
        method: "PATCH",
        contentType: "application/json",
        data: JSON.stringify({
          fullName: $("#fullName").val(),
          birthDate: $("#birthDate").val(),
          address: $("#address").val(),
          country: $("#country").val(),
          gender: $("input[name='gender']:checked").val(),
        }),
        success: function () {
          alert("Data berhasil diupdate!");
          window.location.href = "index.html";
        },
        error: function (err) {
          console.log("Error:", err);
          alert("Gagal mengupdate data!");
        },
      });
    }
  });
});
