//msg box
function showSuccessMsg(type, title, detail) {
    const box = document.getElementById("msgBox");
    const msgTitle = document.getElementById("msgTitle");
    const msgDetail = document.getElementById("msgDetails");

    msgTitle.textContent = title;
    msgDetail.textContent = detail;

    box.classList.remove("success", "error");
    box.classList.add(type);

    box.style.display = "block";
    box.style.opacity = "1";
    box.style.transform = "TranslateY(0)";

    setTimeout(() => {
        box.style.opacity = "0";
        box.style.transform = "translateY(20px)";
        setTimeout(() => box.style.display = "none", 500);
    }, 4000);
}
