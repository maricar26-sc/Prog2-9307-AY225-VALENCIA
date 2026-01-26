function computeGrades() {
    let attendance = parseFloat(document.getElementById("attendance").value);
    let lab1 = parseFloat(document.getElementById("lab1").value);
    let lab2 = parseFloat(document.getElementById("lab2").value);
    let lab3 = parseFloat(document.getElementById("lab3").value);

    if (isNaN(attendance) || isNaN(lab1) || isNaN(lab2) || isNaN(lab3)) {
        alert("Please enter all values correctly.");
        return;
    }

    let labAverage = (lab1 + lab2 + lab3) / 3;
    let classStanding = (attendance * 0.40) + (labAverage * 0.60);

    let requiredPass = (75 - (classStanding * 0.30)) / 0.70;
    let requiredExcellent = (100 - (classStanding * 0.30)) / 0.70;

    let remarks = "";
    if (requiredPass > 100) {
        remarks = "It is not possible to pass based on your current class standing.";
    } else if (requiredPass <= 0) {
        remarks = "You already passed based on your class standing.";
    } else {
        remarks = "You need the shown Prelim Exam score to pass.";
    }

    document.getElementById("result").innerHTML = `
        <p><strong>Lab Work Average:</strong> ${labAverage.toFixed(2)}</p>
        <p><strong>Class Standing:</strong> ${classStanding.toFixed(2)}</p>
        <p><strong>Required Prelim Exam (Pass – 75):</strong> ${requiredPass.toFixed(2)}</p>
        <p><strong>Required Prelim Exam (Excellent – 100):</strong> ${requiredExcellent.toFixed(2)}</p>
        <p><strong>Remarks:</strong> ${remarks}</p>
    `;
}
