$(document).ready(function () {

    // buttons
    $('#saveItemBtn').click(saveItem);
    $('#updateItemBtn').click(updateItem);
    $('#deleteItemBtn').click(deleteItem);

    // Load table
    loadItems();
});

function saveItem() {
    let id = $('#iid').val();
    let name = $('#iname').val();
    let price = parseFloat($('#price').val());
    let quantity = parseInt($('#qty').val());    // convert to number

    $.ajax({
        url: 'http://localhost:8080/api/v1/item',
        method: 'POST',
        contentType: 'application/json',
        data: JSON.stringify({
            id: id,
            name: name,
            price: price,
            quantity: quantity   //  match wenn ona DTO ekt
        }),
        success: function () {
            alert("Item Saved Successfully!");
            loadItems();
            clearItemFields();
        },
        error: function (err) {
            console.log(err);
            alert("Error saving item");
        }
    });
}

function updateItem() {
    let id = $('#iid').val();
    let name = $('#iname').val();
    let price = parseFloat($('#price').val());
    let quantity = parseInt($('#qty').val());

    $.ajax({
        url: 'http://localhost:8080/api/v1/item',
        method: 'PUT',
        contentType: 'application/json',
        data: JSON.stringify({
            id: id,
            name: name,
            price: price,
            quantity: quantity
        }),
        success: function () {
            alert("Item Updated Successfully!");
            loadItems();
            clearItemFields();
        },
        error: function (err) {
            console.log(err);
            alert("Error updating item");
        }
    });
}

function deleteItem() {
    const itemId = $("#iid").val();

    $.ajax({
        url: 'http://localhost:8080/api/v1/item/' + itemId,
        method: 'DELETE',
        success: function () {
            alert("Item Deleted");
            loadItems();
            clearItemFields();
        },
        error: function (error) {
            console.log(error);
            alert("Error deleting item");
        }
    });
}

function loadItems() {
    $.ajax({
        url: 'http://localhost:8080/api/v1/item',
        method: 'GET',
        success: function (res) {
            $('#itemTableBody').empty();

            // Get array from APIResponse
            let items = res.data;

            for (let item of items) {
                let row = `
                    <tr>
                        <td>${item.id}</td>
                        <td>${item.name}</td>
                        <td>${item.price}</td>
                        <td>${item.quantity}</td> 
                        <td>
                            <button onclick="loadItem('${item.id}','${item.name}','${item.price}','${item.quantity}')">Select</button>
                        </td>
                    </tr>
                `;
                $('#itemTableBody').append(row);
            }
        },
        error: function (err) {
            console.log(err);
            alert("Error loading items");
        }
    });
}


function clearItemFields() {
    $('#iid').val('');
    $('#iname').val('');
    $('#price').val('');
    $('#qty').val('');
}

// Load selected item into input fields
function loadItem(id, name, price, quantity) {
    $("#iid").val(id);
    $("#iname").val(name);
    $("#price").val(price);
    $("#qty").val(quantity);
}

// page load
window.onload = function() {
    loadItems();
};
