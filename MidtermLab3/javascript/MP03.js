// MP03 - Search for keyword in CSV dataset

const fs = require("fs");
const readline = require("readline");

// Create interface for user input
const rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout
});

// Ask for dataset path
rl.question("Enter CSV dataset file path: ", function(path){

  // Ask for keyword
  rl.question("Enter keyword to search: ", function(keyword){

    try{

      // Read file
      const data = fs.readFileSync(path, "utf8");

      const rows = data.split("\n");

      let count = 0;

      rows.forEach(row => {
        if(row.toLowerCase().includes(keyword.toLowerCase())){
          console.log(row);
          count++;
        }
      });

      console.log("\nTotal matching rows:", count);

    }catch(err){
      console.log("Error reading file:", err.message);
    }

    rl.close();
  });

});