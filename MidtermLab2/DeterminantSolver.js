const matrix = [
[5,3,6],
[2,4,3],
[1,5,2]
];

function computeMinor(a,b,c,d){
return (a*d)-(b*c);
}

function printMatrix(m){
console.log("┌               ┐");
m.forEach(row=>{
console.log(`│  ${row[0]}  ${row[1]}  ${row[2]}  │`);
});
console.log("└               ┘");
}

function solveDeterminant(m){

console.log("====================================================");
console.log("3x3 MATRIX DETERMINANT SOLVER");
console.log("Student: Maricar Valencia");
console.log("Assigned Matrix:");
console.log("====================================================");

printMatrix(m);

let minor11 = computeMinor(m[1][1],m[1][2],m[2][1],m[2][2]);
let minor12 = computeMinor(m[1][0],m[1][2],m[2][0],m[2][2]);
let minor13 = computeMinor(m[1][0],m[1][1],m[2][0],m[2][1]);

console.log(`Step 1 - Minor M11 = ${minor11}`);
console.log(`Step 2 - Minor M12 = ${minor12}`);
console.log(`Step 3 - Minor M13 = ${minor13}`);

let c11 = m[0][0]*minor11;
let c12 = -m[0][1]*minor12;
let c13 = m[0][2]*minor13;

let det = c11 + c12 + c13;

console.log(`det(M) = ${c11} + (${c12}) + ${c13}`);
console.log("=================================");
console.log("DETERMINANT =",det);

if(det===0){
console.log("The matrix is SINGULAR — it has no inverse.");
}

}

solveDeterminant(matrix);