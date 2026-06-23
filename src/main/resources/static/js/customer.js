const BASE_URL = "http://localhost:8080";
const AUTH = "Basic " + btoa("admin:admin123");

window.onload = loadCustomers;

function saveCustomer() {
    const customer = {
        custId: document.getElementById("custId").value,
        firstName: document.getElementById("firstName").value,
        ssn: document.getElementById("ssn").value
    };

    fetch(BASE_URL + "/customers", {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": AUTH
        },
        body: JSON.stringify(customer)
    })
    .then(res => {
        if (!res.ok) throw new Error("Failed to save customer");
        return res.json();
    })
    .then(() => {
        alert("Customer saved successfully");
        clearForm();
        loadCustomers();
    })
    .catch(err => alert(err.message));
}

function loadCustomers() {
    fetch(BASE_URL + "/customers", {
        headers: {
            "Authorization": AUTH
        }
    })
    .then(res => res.json())
    .then(data => displayCustomers(data))
    .catch(() => alert("Failed to load customers"));
}

function displayCustomers(customers) {
    let rows = "";

    customers.forEach(c => {
        rows += `
            <tr>
                <td>${c.custId}</td>
                <td>${c.firstName}</td>
                <td>${c.ssn}</td>
                <td>
                    <button class="btn btn-sm btn-warning" onclick="editCustomer('${c.custId}', '${c.firstName}', '${c.ssn}')">
                        Edit
                    </button>
                    <button class="btn btn-sm btn-danger" onclick="deleteCustomer('${c.custId}')">
                        Delete
                    </button>
                </td>
            </tr>
        `;
    });

    document.getElementById("customerTable").innerHTML = rows;
}

function editCustomer(custId, firstName, ssn) {
    document.getElementById("custId").value = custId;
    document.getElementById("firstName").value = firstName;
    document.getElementById("ssn").value = ssn;
}

function updateCustomer() {
    const custId = document.getElementById("custId").value;

    const customer = {
        custId: custId,
        firstName: document.getElementById("firstName").value,
        ssn: document.getElementById("ssn").value
    };

    fetch(BASE_URL + "/customers/" + custId, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json",
            "Authorization": AUTH
        },
        body: JSON.stringify(customer)
    })
    .then(res => {
        if (!res.ok) throw new Error("Update API not available or failed");
        return res.json();
    })
    .then(() => {
        alert("Customer updated successfully");
        clearForm();
        loadCustomers();
    })
    .catch(err => alert(err.message));
}

function deleteCustomer(custId) {
    if (!confirm("Are you sure you want to delete this customer?")) return;

    fetch(BASE_URL + "/customers/" + custId, {
        method: "DELETE",
        headers: {
            "Authorization": AUTH
        }
    })
    .then(res => {
        if (!res.ok) throw new Error("Delete API not available or failed");
        alert("Customer deleted successfully");
        loadCustomers();
    })
    .catch(err => alert(err.message));
}

function searchCustomer() {
    const name = document.getElementById("searchName").value;

    fetch(BASE_URL + "/customers/name/" + name, {
        headers: {
            "Authorization": AUTH
        }
    })
    .then(res => res.json())
    .then(data => displayCustomers(data))
    .catch(() => alert("Search failed"));
}

function clearForm() {
    document.getElementById("custId").value = "";
    document.getElementById("firstName").value = "";
    document.getElementById("ssn").value = "";
}