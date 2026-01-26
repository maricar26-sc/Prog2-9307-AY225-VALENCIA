// 5 users and passwords
const users = [
    { username: "Marii", password: "26262" },
    { username: "Ricar", password: "21212" },
    { username: "Nashi", password: "22222" },
    { username: "Nabii", password: "23232" },
    { username: "Haiii", password: "13131" }
];

const beep = new Audio("soundeffect.wav");
let attendance = [];

document.getElementById("loginForm").addEventListener("submit", function (event) {
    event.preventDefault();

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    // Check length (exactly 5 characters)
    if (username.length !== 5 || password.length !== 5) {
        document.getElementById("message").textContent =
            "Username and Password must be exactly 5 characters.";
        document.getElementById("timestamp").textContent = "";
        beep.play();
        return;
    }

    // Check if user exists
    const validUser = users.find(
        user => user.username === username && user.password === password
    );

    if (validUser) {
        const now = new Date();
        const timestamp = now.toLocaleString();

        document.getElementById("message").textContent =
            "Login successful! Welcome, " + username;
        document.getElementById("timestamp").textContent =
            "Login Time: " + timestamp;

        attendance.push({
            user: username,
            time: timestamp
        });

        generateAttendanceFile(username, timestamp);
    } else {
        document.getElementById("message").textContent =
            "Incorrect username or password!";
        document.getElementById("timestamp").textContent = "";
        beep.play();
    }
});

// Generate attendance file
function generateAttendanceFile(username, timestamp) {
    const attendanceData =
        "Attendance Summary\n\n" +
        "Username: " + username + "\n" +
        "Timestamp: " + timestamp + "\n";

    const blob = new Blob([attendanceData], { type: "text/plain" });
    const link = document.createElement("a");

    link.href = URL.createObjectURL(blob);
    link.download = "Attendance_Summary.txt";
    link.click();
}
