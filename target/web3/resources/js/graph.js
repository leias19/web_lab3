const style = "cornflowerblue";

function drawAxis(canvas, context) {
    const centerX = canvas.width / 2;
    const centerY = canvas.height / 2;

    context.beginPath();
    context.moveTo(0, centerY);
    context.lineTo(canvas.width, centerY);
    context.moveTo(centerX, 0);
    context.lineTo(centerX, canvas.height);

    context.strokeStyle = "black";
    context.lineWidth = 2;
    context.stroke();
}

function drawGrid(canvas, context) {
    const step = 50;
    context.strokeStyle = "lightgray";
    context.lineWidth = 1;

    for (let x = 0; x <= canvas.width; x += step) {
        context.beginPath();
        context.moveTo(x, 0);
        context.lineTo(x, canvas.height);
        context.stroke();
    }

    for (let y = 0; y <= canvas.height; y += step) {
        context.beginPath();
        context.moveTo(0, y);
        context.lineTo(canvas.width, y);
        context.stroke();
    }
}

function drawCircle(context, centerX, centerY, radius, startAngle, endAngle, counterclockwise = false) {
    context.beginPath();
    context.moveTo(centerX, centerY);
    context.arc(centerX, centerY, radius, startAngle, endAngle, counterclockwise);
    context.closePath();
    context.strokeStyle = style;
    context.stroke();
}

function drawRect(context, x, y, width, height) {
    context.beginPath();
    context.rect(x, y, width, height);
    context.closePath();
    context.strokeStyle = style;
    context.stroke();
}

function drawTriangle(context, x1, y1, x2, y2, x3, y3) {
    context.beginPath();
    context.moveTo(x1, y1);
    context.lineTo(x2, y2);
    context.lineTo(x3, y3);
    context.closePath();
    context.strokeStyle = style;
    context.stroke();

}

function drawCoords(canvas, context, R) {
    const centerX = canvas.width / 2;
    const centerY = canvas.height / 2;
    const step = R / 2;

    context.fillStyle = "black";
    context.font = "12px Arial";
    context.textAlign = "center";

    context.fillText("R", centerX + R, centerY + 15);
    context.fillText("R/2", centerX + step, centerY + 15);
    context.fillText("-R/2", centerX - step, centerY + 15);
    context.fillText("-R", centerX - R, centerY + 15);

    context.fillText("R", centerX - 15, centerY - R);
    context.fillText("R/2", centerX - 15, centerY - step);
    context.fillText("-R/2", centerX - 15, centerY + step);
    context.fillText("-R", centerX - 15, centerY + R);
}

function drawPoint(context, canvas, x, y, rValue, isIn) {
    const centerX = canvas.width / 2;
    const centerY = canvas.height / 2;
    const scaleFactor = 50 ;

    const canvasX = centerX + x * scaleFactor;
    const canvasY = centerY - y * scaleFactor;

    context.beginPath();
    context.arc(canvasX, canvasY, 5, 0, 2 * Math.PI);
    context.closePath();
    context.fillStyle = isIn ? 'green' : 'red'; // Цвет точки
    context.fill();
}

function drawGraph(canvas, context) {
    const rValue = parseFloat(document.getElementById("form:r").value);

    const R = 50 * rValue;
    canvas.width = 500;
    canvas.height = 500;

    const centerX = canvas.width / 2;
    const centerY = canvas.height / 2;

    drawGrid(canvas, context);
    drawCircle(context, centerX, centerY, R, Math.PI, 3 * Math.PI / 2);
    drawRect(context, centerX, centerY, -R / 2, R);
    drawTriangle(context, centerX, centerY, centerX, centerY - R, centerX + R, centerY);
    drawAxis(canvas, context);
    drawCoords(canvas, context, R);

    recalculatePoints(context, canvas, rValue);
}

function graphInit() {
    const canvas = document.getElementById("plot-canvas");
    const context = canvas.getContext("2d");

    drawGraph(canvas, context);

    if (!canvas.dataset.initialized) {
        canvas.addEventListener("click", (event) => handleClick(event, canvas));
        canvas.dataset.initialized = true;
    }
}

function handleClick(event, canvas) {
    const rValue = parseFloat(document.getElementById("form:r").value);
    if (isNaN(rValue) || rValue <= 0) {
        alert("Пожалуйста, выберите значение R.");
        return false;
    }

    const rect = canvas.getBoundingClientRect();
    const clickX = event.clientX - rect.left;
    const clickY = event.clientY - rect.top;

    const centerX = canvas.width / 2;
    const centerY = canvas.height / 2;
    const scaleFactor = 50 ;

    const x = (clickX - centerX) / scaleFactor;
    const y = (centerY - clickY) / scaleFactor;

    console.log(`Координаты: x = ${x.toFixed(2)}, y = ${y.toFixed(2)}`);

    const existingRows = document.querySelectorAll('.resultTable tbody tr');
    let alreadyExists = false;

    existingRows.forEach(row => {
        const cells = row.querySelectorAll('td');
        const existingX = parseFloat(cells[0].textContent.trim());
        const existingY = parseFloat(cells[1].textContent.trim());

        if (Math.abs(existingX - x) < 0.01 && Math.abs(existingY - y) < 0.01) {
            alreadyExists = true;
        }
    });

    if (!alreadyExists) {
        document.getElementById("form:x").value = x.toFixed(2);
        document.getElementById("form:y").value = y.toFixed(2);
        activateButton();
    }
}

function activateButton() {
    const button = document.getElementById("form:submit");
    if (button) {
        button.click();
    } else {
        console.error("Кнопка с ID 'submit' не найдена.");
    }
}

window.onload = function () {
    const canvas = document.getElementById("plot-canvas");
    if (canvas) {
        graphInit();
    } else {
        console.error("Элемент canvas с id 'plot-canvas' не найден.");
    }
};


function isPointInArea(x, y, r) {
    if (x <= 0 && y >= 0) {
        return x * x + y * y <= r * r;
    }
    if (x >= 0 && y >= 0) {
        return y <= r && x <= r && (x+y)<=r;
    }
    if (x <= 0 && y <= 0) {
        return x >= -r / 2 && y >= -r;
    }
    return false;
}

function recalculatePoints(context, canvas, rValue) {
    const rows = document.querySelectorAll('.resultTable tbody tr');

    rows.forEach(row => {
        const cells = row.querySelectorAll('td');

        const x = parseFloat(cells[0].textContent.trim());
        const y = parseFloat(cells[1].textContent.trim());
        const isIn = isPointInArea(x, y, rValue);

        drawPoint(context, canvas, x, y, rValue, isIn);
    });
}








