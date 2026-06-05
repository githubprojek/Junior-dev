// AGES CALC
function hitungUmur(birthDate) {
  let today = new Date();
  let birth = new Date(birthDate);

  let age = today.getFullYear() - birth.getFullYear();
  let monthDiff = today.getMonth() - birth.getMonth();

  if (monthDiff < 0 || (monthDiff === 0 && today.getDate() < birth.getDate())) {
    age--;
  }

  return age;
}

// DATE FORMAT
function formatDate(dateString) {
  let date = new Date(dateString);
  let months = ["Jan", "Feb", "Mar", "Apr", "Mei", "Jun", "Jul", "Agu", "Sep", "Okt", "Nov", "Des"];

  let day = date.getDate();
  let month = months[date.getMonth()];
  let year = date.getFullYear();

  return `${day}-${month}-${year}`;
}

//For rendering table
function renderTable(data) {
  let tbody = $("#tableBody");
  tbody.empty();

  $.each(data, function (index, users) {
    tbody.append(`
      <tr>
        <th scope="row">${index + 1}</th>
        <td>${users.nik}</td>
        <td>${users.fullName}</td>
        <td>${hitungUmur(users.birthDate)}</td>
        <td>${formatDate(users.birthDate)}</td>
        <td>${users.gender}</td>
        <td>${users.address}</td>
        <td>${users.country}</td>
        <td class="d-flex gap-1">
          <button class="btn btn-warning btn-sm" onclick="updateUser('${users.nik}', 'detail')">Detail</button>
          <button class="btn btn-primary btn-sm" onclick="updateUser('${users.nik}', 'update')">Edit</button>
          <button class="btn btn-danger btn-sm" onclick="deleteUser('${users.nik}')">Delete</button>
        </td>
      </tr>
    `);
  });
}
