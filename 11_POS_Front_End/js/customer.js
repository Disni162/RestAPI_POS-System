$(document).ready(function () {


    $('#saveBtn').click(saveCustomer);
    $('#updateBtn').click(updateCustomer);
    $('#deleteBtn').click(deleteCustomer);


    loadCustomers();
});


function saveCustomer() {

    let id = $('#cid').val();
    let name = $('#name').val();
    let address = $('#address').val();

    $.ajax({
        url: 'http://localhost:8080/api/v1/customer',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify({
            id: id,
            name: name,
            address: address
        }),
        success: function (res) {
            // alert("Saved Successfully!");
            if (res.status===201){
                alert(res.message)
            }else {
                alert("customer not saved succecfully")
            }
            loadCustomers();   // reload table
            clearFields();
        },
        error: function (err) {
            console.log(err);
            alert("Error saving customer");
        }
    });
}

function updateCustomer() {

    let id = $('#cid').val();
    let name = $('#name').val();
    let address = $('#address').val();

    $.ajax({
        url: 'http://localhost:8080/api/v1/customer',
        method: 'PUT',
        contentType: 'application/json',
        data: JSON.stringify({
            id: id,
            name: name,
            address: address
        }),
        success: function (res) {
            alert("Customer Updated Successfully!");
            loadCustomers();
            clearFields();
        },
        error: function (err) {
            console.log(err);
            alert("Error updating customer");
        }
    });
}

function deleteCustomer() {
    const custId = $("#cid").val(); // Match the input field ID

    if (!custId) {
        alert("Please enter/select a customer ID to delete");
        return;
    }

    $.ajax({
        url: 'http://localhost:8080/api/v1/customer/' + custId,
        method: 'DELETE',
        success: function(response) {
            alert("Customer deleted successfully!");
            getAll(); // refresh table
            clearFields(); // clear input fields
        },
        error: function(error) {
            console.log(error);
            alert("Error deleting customer");
        }
    });
}



function loadCustomers() {

    $.ajax({
        url: 'http://localhost:8080/api/v1/customer', // make sure this is backend port
        method: 'GET',
        success: function (res) {

            $('#customerTableBody').empty();

            // res.data contains the array
            const customers = res.data;

            if (!customers || customers.length === 0) {
                $('#customerTableBody').append(`<tr><td colspan="4">No customers found</td></tr>`);
                return;
            }

            for (let customer of customers) {
                let row = `
                    <tr>
                        <td>${customer.id}</td>
                        <td>${customer.name}</td>
                        <td>${customer.address}</td>
                        <td>
                            <button onclick="loadCustomer('${customer.id}','${customer.name}','${customer.address}')">Select</button>
                        </td>
                    </tr>
                `;
                $('#customerTableBody').append(row);
            }
        },
        error: function (err) {
            console.log(err);
            alert("Error loading customers");
        }
    });
}




function clearFields() {
    $('#cid').val('');
    $('#name').val('');
    $('#address').val('');
}


function getAll() {
    $.ajax({
        url: 'http://localhost:8080/api/v1/customer',
        method: 'GET',
        success: function(res) {
            let tbody = $("#customers tbody");
            tbody.empty();

            const customers = res.data; // <-- MUST access data

            if (!customers || customers.length === 0) {
                tbody.append(`<tr><td colspan="4">No customers found</td></tr>`);
                return;
            }

            customers.forEach(function(c) {
                tbody.append(`<tr>
                    <td>${c.id}</td>
                    <td>${c.name}</td>
                    <td>${c.address}</td>
                    <td>
                        <button onclick="loadCustomer('${c.id}','${c.name}','${c.address}')">Select</button>
                    </td>
                </tr>`);
            });
        },
        error: function(err) {
            console.log(err);
        }
    });
}


//load selected customer into input fields
function loadCustomer(id, name, address) {
    $("#cid").val(id);
    $("#name").val(name);
    $("#address").val(address);
}

// Call getAll on page load
window.onload = function() {
    getAll();
};



