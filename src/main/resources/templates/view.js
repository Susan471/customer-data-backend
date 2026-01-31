async function loadEmployees() {
    const get = await fetch("http://localhost:8085/api/employees");
    const data = await get.json();


    const table = document.getElementById("empTable");

    for (let i = 0; i < data.length; i++) {
        const row = document.createElement("tr");
        row.id = `row-${data[i].empCode}`;


        const codeCell = document.createElement("td");
        codeCell.textContent = data[i].empCode

        const nameCell = document.createElement("td");
        nameCell.textContent = data[i].empName;

        const phoneCell = document.createElement("td");
        phoneCell.textContent = data[i].empPhoneno;

        const emailCell = document.createElement("td");
        emailCell.textContent = data[i].empEmailId;

        const actionCell = document.createElement("td");
        actionCell.classList.add("action-buttons");

        const empId = data[i].id;
        const empName = data[i].empName;
        const empCode1 = data[i].empCode;
        const empPhoneno = data[i].empPhoneno;
        const empEmailId = data[i].empEmailId;

        const editCell = document.createElement("button");
        editCell.classList.add("edit-btn");
        editCell.innerHTML = `
            <i class="fa fa-edit"></i>
            <span class="btn-text">Edit</span>
        `;



        const deleteCell = document.createElement("button");
        deleteCell.classList.add("delete-btn");
        deleteCell.innerHTML = `
           <i class="fa fa-trash"></i>
           <span class="btn-text">Delete</span>
       `;

        editCell.addEventListener("click",()=>{
        localStorage.setItem("empEditData",JSON.stringify({
          empId,
          empName,
          empCode1,
          empPhoneno,
          empEmailId
        }));
                window.location.href="EditEmployee.html";
              });





           const empCode = data[i].empCode;


            deleteCell.addEventListener("click", () => {
                deleteEmployee(empId,empCode);
            });


        actionCell.appendChild(editCell)
        actionCell.appendChild(deleteCell)

        row.appendChild(codeCell)
        row.appendChild(nameCell)
        row.appendChild(phoneCell)
        row.appendChild(emailCell)
        row.appendChild(actionCell)


        table.appendChild(row)

}
}

async function deleteEmployee(empId,empCode) {



    try {
        const response = await fetch(`http://localhost:8085/api/employees/${empId}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Failed to delete employee");
        }

        showSuccessMsg("success", "Success", "Employee deleted "+empCode+" successfully!")

        // Remove from table
        const row = document.getElementById(`row-${empCode}`);
        if (row) row.remove();

    } catch (err) {
        console.error(err);
        showSuccessMsg("error", "Failed","Error deleting employee!");
    }
}

loadEmployees();

