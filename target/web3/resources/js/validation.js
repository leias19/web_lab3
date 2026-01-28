function showError(message) {
    const errorContainer = document.getElementById("error-message2");
    errorContainer.style.display = "block";
    errorContainer.innerHTML = message;

    setTimeout(hideError, 5000);
}

function hideError() {
    const errorContainer = document.getElementById("error-message2");
    errorContainer.style.display = "none";
}


function validateForm() {
    let xInput = document.getElementById('form:x');

    let xValue = parseFloat(xInput.value);

    if (isNaN(xValue) || xValue < -5 || xValue > 3) {
        alert("Пожалуйста, введите корректное значение для координаты X (-5 ... 3).");
        return false;
    }

    const checkboxes = document.querySelectorAll('.checkbox-r');
    const atLeastOneChecked = Array.from(checkboxes).some(checkbox => checkbox.checked);

    if (!atLeastOneChecked) {
        alert("Пожалуйста, выберите хотя бы один радиус R.");
        return false;
    }
    return true;
}

function resetForm() {
    document.getElementById("form:x").value = "0.0";
    document.querySelector(".selected-y-value").innerText = "0.0";
}


document.querySelectorAll(".btn-y").forEach(function (button) {
    button.addEventListener("click", function () {
        document.querySelectorAll(".btn-y").forEach(function (btn) {
            btn.classList.remove("selected");
        });
        button.classList.add("selected");
    });
});

function onAjax(data) {
    const status = data.status;
    switch (status) {
        case "success":
            const canvas = document.getElementById("plot-canvas");
            const context = canvas.getContext("2d");
            drawGraph(canvas, context);
            resetForm();
            break;
    }
}

