const fs = require("fs");
const readline = require("readline");

const rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout
});

rl.question("Enter CSV dataset file path: ", function(path){

  rl.question("Enter column number (starting at 0): ", function(col){

    try{

      const data = fs.readFileSync(path, "utf8");

      const rows = data.split("\n");

      rows.forEach(row => {

        const columns = row.split(",");

        if(col < columns.length){
          console.log(columns[col]);
        }

      });

    }catch(err){
      console.log("Error:", err.message);
    }

    rl.close();

  });

});