async function getAccounts() {
    const URL = "http://localhost:8080/accounts/"
    const owner = document.getElementById("owner").value;
    try {
        const response = await fetch(URL + owner);
        const accounts = await response.json();

        if (!response.ok) {
            alert("an error occured")
        } else {
            var selectText = "<select name='account' id='account'>";
            for (acc of accounts) {
                selectText += "<option  value='" + acc.id + "'>[Acc Id:" + acc.id + "] " + acc.balance + "TL </option>";
            }
            selectText += "</select>";
            document.getElementById("accList").innerHTML = selectText;
            const total = accounts.reduce((sum, acc) => sum + acc.balance, 0);
            document.getElementById("sum").innerHTML = total;
        }
    } catch (error) {
        console.log(error)
    }
}
const makeTransaction = async (event) => {
    event.preventDefault();
    const form = new FormData(event.target)
    const id=form.get("account");
    const trxAmount=form.get("transactionAmount");
    const trxType=form.get("transactionType");

    const transaction={
        "accountId":id,
        "amount":trxAmount,
        "type":trxType
    }

    alert(JSON.stringify(transaction))
     try {
        const options = {
            method: 'POST',
            body: JSON.stringify(transaction),
            headers: new Headers({
                'Content-Type': 'application/json'
            })
        }

        const response = await fetch("http://localhost:8080/transactions", options);
        const result = await response.json();

        if (!response.ok) {
            alert("an error occured")
        } else {
            
            //alert("Transaction posted successfully. Trx Id:" + result.id)
            await getAccounts();
            document.getElementById("transactionAmount").value="";
        }
        
    } catch (error) {
        console.log(error)
    }

}

function getTransactions() {
    let tableStr = "<table border='1'>";
    tableStr += "<tr><th>Amount</th><th>Type</th><th>Date</th><th>Add Info</th></tr>";
    transactions.forEach(trx => {
        tableStr += "<tr><td>" + trx.amount + "</td><td>" + trx.type + "</td><td>" + trx.date + "</td><td>ATM</td></tr>";
    });

    tableStr += "</table>";
    document.getElementById("trxList").innerHTML = tableStr;
}

async function saveAccount(event) {
    event.preventDefault();
    const owner = document.getElementById("owner").value;
    const balance = document.getElementById("balance").value;
    const URL = "http://localhost:8080/accounts"
    const acc = {
        "owner": owner,
        "balance": balance
    }
    alert(JSON.stringify(acc))

    try {
        const options = {
            method: 'POST',
            body: JSON.stringify(acc),
            headers: new Headers({
                'Content-Type': 'application/json'
            })
        }

        const response = await fetch(URL, options);
        const result = await response.json();

        if (!response.ok) {
            alert("an error occured")
        } else {
            const account = result;
            alert("Bank Account created successfully. AccountId:" + account.id)

        }
        event.target.submit()
    } catch (error) {
        console.log(error)
    }
}