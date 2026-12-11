function getAccounts() {
    var selectText="<select name='account' id='account'>";
    for (acc of accounts) {
        selectText+="<option value='" + acc.id + "'>" + acc.id + "/" + acc.balance + "TL </option>";
    }
    selectText+="</select>";
    document.getElementById("accList").innerHTML = selectText;
   const total = accounts.reduce((sum, acc) => sum + acc.balance, 0);
   document.getElementById("sum").innerHTML = total;

}

    


function getTransactions(){
    let tableStr="<table border='1'>";
    tableStr+="<tr><th>Amount</th><th>Type</th><th>Date</th><th>Add Info</th></tr>";
    transactions.forEach(trx=>{
        tableStr+="<tr><td>"+trx.amount+"</td><td>"+trx.type+"</td><td>"+trx.date+"</td><td>ATM</td></tr>";
    });

    tableStr+="</table>";
    document.getElementById("trxList").innerHTML=tableStr;
}

