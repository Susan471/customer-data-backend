

const empData = JSON.parse(localStorage.getItem("empEditData"));


if(empData){
       document.getElementById("empName").value = empData.empName;
       document.getElementById("empCode").value = empData.empCode1;
       document.getElementById("empPhoneno").value = empData.empPhoneno;
       document.getElementById("empEmail").value = empData.empEmailId;

}

 const form = document.getElementById("editEmployeeForm")

 form.addEventListener("submit", async(event)=>{
  event.preventDefault();


  const UpdateEmployee ={
    empName: document.getElementById("empName").value,
    empCode: document.getElementById("empCode").value,
    empPhoneno: document.getElementById("empPhoneno").value,
    empEmailId: document.getElementById("empEmail").value

  };

  try{
    const response = await fetch(`http://localhost:8085/api/employees/${empData.empId}`,{
      method:"PUT",
      headers:{
       "Content-Type" :"application/json"
      },
      body:JSON.stringify(UpdateEmployee)
   } );

   if(!response.ok){
     throw new Error("Failed to Update employee");
   }

   showSuccessMsg("success","Success", empData.empCode1 + " Updated Successfully");

   localStorage.removeItem("empEditData");
  }
   catch(error){
     console.error(error);
     showSuccessMsg("error","Failed","Error updating Employee");
   }

 });


