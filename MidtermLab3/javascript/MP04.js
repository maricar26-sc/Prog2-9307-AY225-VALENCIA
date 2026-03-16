const fs = require("fs");
const readline = require("readline");

const rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout
});

rl.question("Enter CSV dataset file path: ", function(path){

  try{

    const data = fs.readFileSync(path, "utf8");

    const rows = data.split("\n");

    let validRows = 0;

    rows.forEach(row => {
      if(row.trim() !== ""){
        validRows++;
      }
    });

    console.log("Total valid rows:", validRows);

  }catch(err){
    console.log("Error:", err.message);
  }

  rl.close();

});