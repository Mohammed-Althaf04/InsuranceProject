const BASE = "http://localhost:8080";
const AUTH = "Basic " + btoa("admin:admin123");

function addPayment() {
    fetch(BASE + "/payments", {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": AUTH
        },
        body: JSON.stringify({
            paymentNum: paymentNum.value,
            amount: amount.value,
            policy: { policyNum: policyNum.value }
        })
    }).then(() => {
        alert("Payment added");
        loadPayments();
    });
}

function loadPayments() {
    fetch(BASE + "/payments", {
        headers: {"Authorization": AUTH}
    })
    .then(res => res.json())
    .then(data => {
        let rows = "";
        data.forEach(p => {
            rows += `
                <tr>
                    <td>${p.paymentNum}</td>
                    <td>${p.amount}</td>
                    <td>${p.policy?.policyNum || ""}</td>
                </tr>
            `;
        });
        paymentTable.innerHTML = rows;
    });
}