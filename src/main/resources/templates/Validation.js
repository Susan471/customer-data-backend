function validatePhoneno(){
    const phoneno = document.getElementById("empPhoneno").value.trim();
    if(!phoneno){
        return
    }
    if(phoneno.length!==10){
        showSuccessMsg("error","Invalid","Phone number must be exactly 10 digits")
        setTimeout(()=>{
            document.getElementById("empPhoneno").focus();
            },500);

        }
    }
function validateEmail() {
    const email = document.getElementById("empEmail").value.trim();
 if(!email){
     return
 }
 const emailPattern = /^[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,}$/;
 if(!emailPattern.test(email)){
     showSuccessMsg("error","Invalid","Please enter the vaild email ID,(e.g. name@example.com)!");
     setTimeout(()=>{
         document.getElementById("empEmail").focus();
     },500);

 }

}


async function checkDuplicateCode() {
    const code = document.getElementById("empCode").value.trim();
    if (!code) {
        return;
    }
    if (typeof empData !== "undefined" && empData.empCode1 === code) {
        return;   // Skip duplicate check when do edit
    }

    const empCodeResponse = await fetch(`http://localhost:8085/api/employees/checkEmpCode/${code}`);

    const empCodeExists = await empCodeResponse.json();

    if (empCodeExists === true) {
        showSuccessMsg("error", "Duplicate", "Employee code already exists!")
        setTimeout(() => document.getElementById("empCode").focus(), 500);
    }

}

async function checkDuplicatePhoneno() {
    const phone = document.getElementById("empPhoneno").value.replace(/\D/g,'').trim();
    if (!phone) {
        return;
    }
     if (typeof empData !== "undefined" && empData.empPhoneno === phone) {
            return;   // Skip duplicate check when do edit
        }

    const empPhoneResponse = await fetch(`http://localhost:8085/api/employees/checkEmpPhoneno/${phone}`);

    const empPhoneExists = await empPhoneResponse.json();

    if (empPhoneExists === true || empPhoneExists==="true") {
        showSuccessMsg("error", "Duplicate", "Employee Phoneno already exists!")
        setTimeout(() => document.getElementById("empPhoneno").focus(), 500);
    }
}

async function checkDuplicateEmail() {
    const email = document.getElementById("empEmail").value.trim();
    if (!email) {
        return;
    }

      if (typeof empData !== "undefined" && empData.empEmailId === email) {
                return;   // Skip duplicate check when do edit
            }

    const empEmailResponse = await fetch(`http://localhost:8085/api/employees/checkEmpEmail/${email}`);

    const empEmailExists = await empEmailResponse.json();

    if (empEmailExists === true) {
        showSuccessMsg("error", "Duplicate", "Employee Email already exists!")
        setTimeout(() => document.getElementById("empEmail").focus(), 500);
    }
}

//if click add button that goes previous button
function goBack(){
    window.location.href="./EmployeeDataTable.html";
}

