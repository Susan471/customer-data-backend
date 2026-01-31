const form = document.getElementById("employeeForm");
const list = document.getElementById("employeeList");


form.addEventListener("submit", async function (event) {
    event.preventDefault();

    const emp = {
        empName: document.getElementById("empName").value.trim(),
        empCode: document.getElementById("empCode").value.trim(),
        empPhoneno: document.getElementById("empPhoneno").value.trim(),
        empEmailId: document.getElementById("empEmail").value.trim(),
    };



    if (!emp.empName || !emp.empCode || !emp.empEmailId || !emp.empPhoneno) {
        alert("Please fill all the fields before submitting");
        return;
    }

    try {
        const response = await fetch("http://localhost:8085/api/employees/addemployees", {
            method: "POST",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify(emp),
        });


        const responseText = await response.text();
        if (response.ok) {
            showSuccessMsg("success", "Success", "Employee added successfully!")
            document.getElementById("employeeForm").reset();
            setTimeout(()=>{
                window.location.href = "./EmployeeDataTable.html";
            },4000);

        }
        else {
            showSuccessMsg("error", "Failed", responseText)
        }
    } catch (error) {
        showSuccessMsg("error", "Failed", "Unable to connect server!");
        console.error("error", error);

    }
});


