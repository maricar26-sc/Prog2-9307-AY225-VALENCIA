/*
 * Student Record System
 * Name: Maricar valencia
 * Student ID: [23-0818-605]
 */
 
//(mock data)
const csvData = `
103912723,Sawyer,Kaman,47,93,1,42,3
281581047,Berti,Finch,64,70,16,79,65
064000185,Jeff,Brogiotti,18,87,55,72,7
091916093,Elissa,Peaden,98,92,78,57,15
041201703,Skipp,Leet,82,85,86,63,79
243073632,Otha,Lynskey,46,68,9,78,56
113001077,Staford,Darell,37,24,64,77,50
103106843,Tony,Cole,34,30,37,71,51
221472776,Kleon,Caskie,5,54,34,42,91
075901642,Mathilde,Lembrick,75,69,29,70,60
104000702,Lita,McCroft,19,9,13,53,28
226072375,Terrijo,Tersay,8,63,7,96,80
253173661,Janot,Wittleton,68,4,86,56,41
264271361,Dalis,Marrable,68,19,26,28,56
075907497,Elisabeth,Girsch,81,62,74,77,95
113104521,Abe,Bovingdon,86,100,51,57,73
062000080,Luca,Spir,71,30,74,44,7
322271096,Colby,Greatex,73,10,74,78,52
071111986,Bobine,Parres,12,98,49,88,38
103000800,Aarika,Sporrij,92,67,67,76,82
091404369,Ajay,Marnes,26,19,98,80,81
051404260,Duane,Novotni,24,50,45,82,88
081501489,Glennie,Colquite,61,6,41,10,46
063292499,Nicol,Dicks,16,48,85,36,82
`;
 
// Parse CSV into array of objects
let students = csvData.trim().split("\n").map(line => {
    let [id, name, lab1, lab2, lab3, prelim, attendance] = line.split(",");
    return { id, name, lab1, lab2, lab3, prelim, attendance };
});
 
// Render function
function render() {
    const tableBody = document.getElementById("tableBody");
    tableBody.innerHTML = "";
 
    students.forEach((s, index) => {
        tableBody.innerHTML += `
            <tr>
                <td>${s.id}</td>
                <td>${s.name}</td>
                <td>${s.lab1}</td>
                <td>${s.lab2}</td>
                <td>${s.lab3}</td>
                <td>${s.prelim}</td>
                <td>${s.attendance}</td>
                <td><button onclick="deleteStudent(${index})">Delete</button></td>
            </tr>
        `;
    });
}
 
// Create
function addStudent() {
    let id = document.getElementById("id").value;
    let name = document.getElementById("name").value;
    let lab1 = document.getElementById("lab1").value;
    let lab2 = document.getElementById("lab2").value;
    let lab3 = document.getElementById("lab3").value;
    let prelim = document.getElementById("prelim").value;
    let attendance = document.getElementById("attendance").value;
 
    if (!id || !name) {
        alert("Please enter at least ID and Name!");
        return;
    }
 
    students.push({ id, name, lab1, lab2, lab3, prelim, attendance });
    render();
 
    // Clear input fields
    document.getElementById("id").value = "";
    document.getElementById("name").value = "";
    document.getElementById("lab1").value = "";
    document.getElementById("lab2").value = "";
    document.getElementById("lab3").value = "";
    document.getElementById("prelim").value = "";
    document.getElementById("attendance").value = "";
 
    // Show success message
    showMessage("Student successfully added!");
}
 
// Delete
function deleteStudent(index) {
    students.splice(index, 1);
    render();
}
 
// Temporary message function
function showMessage(message) {
    const msgDiv = document.createElement("div");
    msgDiv.innerText = message;
    msgDiv.style.position = "fixed";
    msgDiv.style.top = "20px";
    msgDiv.style.right = "20px";
    msgDiv.style.backgroundColor = "#000";
    msgDiv.style.color = "#fff";
    msgDiv.style.padding = "10px 20px";
    msgDiv.style.borderRadius = "5px";
    msgDiv.style.fontWeight = "600";
    msgDiv.style.boxShadow = "0 0 10px rgba(0,0,0,0.5)";
    msgDiv.style.zIndex = "1000";
 
    document.body.appendChild(msgDiv);
 
    // Remove
    setTimeout(() => {
        msgDiv.remove();
    }, 2000);
}
 
// Load data on startup
render();