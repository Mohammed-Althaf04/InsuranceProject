const BASE = "http://localhost:8080";
const AUTH = "Basic " + btoa("admin:admin123");

function submitClaim() {
    fetch(BASE + "/claims", {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": AUTH
        },
        body: JSON.stringify({
            claimId: claimId.value,
            status: "PENDING",
            policy: { policyNum: policyNum.value }
        })
    }).then(() => {
        alert("Claim submitted");
        loadClaims();
    });
}

function loadClaims() {
    fetch(BASE + "/claims", {
        headers: {"Authorization": AUTH}
    })
    .then(res => res.json())
    .then(data => {
        let rows = "";

        data.forEach(c => {
            rows += `
            <tr>
                <td>${c.claimId}</td>
                <td>${c.status}</td>
                <td>${c.policy?.policyNum || ""}</td>
                <td>
                    <button class="btn btn-success btn-sm" onclick="approve('${c.claimId}')">Approve</button>
                    <button class="btn btn-danger btn-sm" onclick="reject('${c.claimId}')">Reject</button>
                </td>
            </tr>`;
        });

        claimTable.innerHTML = rows;
    });
}

function approve(id) {
    fetch(BASE + "/claims/" + id + "/approve", {
        method: "PUT",
        headers: {"Authorization": AUTH}
    }).then(() => loadClaims());
}

function reject(id) {
    fetch(BASE + "/claims/" + id + "/reject", {
        method: "PUT",
        headers: {"Authorization": AUTH}
    }).then(() => loadClaims());
}