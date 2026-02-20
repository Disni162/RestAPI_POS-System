let cart = [];

$(document).ready(function () {

    loadItemDropdown();
    loadCustomers();

    // ADD TO CART
    $('#addToCart').click(function () {
        const selected = $('#itemSelect').find(':selected');
        const itemId = selected.val();
        const text = selected.text();
        const price = parseFloat(selected.data('price'));
        const qty = parseInt($('#qty').val());

        if (!itemId || !qty || qty <= 0) {
            alert("Select an item and enter a valid quantity");
            return;
        }

        const existing = cart.find(i => i.id === itemId);
        if (existing) {
            existing.qty += qty;
            existing.total = existing.qty * existing.price;
        } else {
            cart.push({
                id: itemId,
                name: text.split('-')[1].trim(),
                price: price,
                qty: qty,
                total: price * qty
            });
        }

        renderCart();
        $('#qty').val('');
    });

    // PLACE ORDER
    $('#placeOrder').click(function () {
        if(cart.length === 0){
            alert("Cart is empty!");
            return;
        }

        const order = {
            orderId: $('#orderId').val(),
            customerId: $('#customerSelect').val(),
            total: parseFloat($('#grandTotal').text()),
            orderDetails: cart.map(i => ({
                itemId: i.id,
                quantity: i.qty,
                price: i.price
            }))
        };

        if(!order.orderId || !order.customerId){
            alert("Enter Order ID and select a customer");
            return;
        }

        $.ajax({
            url: "http://localhost:8080/api/v1/order",
            method: "POST",
            contentType: "application/json",
            data: JSON.stringify(order),
            success: function () {
                alert("Order Saved Successfully!");
                cart = [];
                renderCart();
                $('#orderId').val('');
                $('#customerSelect').val('');
            },
            error: function (err) {
                console.log(err.responseJSON || err);
                alert("Order Failed: Check console for details");
            }
        });
    });

});

// CART TABLE
function renderCart() {
    const tbody = $('#orderTableBody'); // must match HTML
    tbody.empty();
    let total = 0;

    cart.forEach(i => {
        total += i.total;
        tbody.append(`
            <tr>
                <td>${i.id}</td>
                <td>${i.name}</td>
                <td>${i.price.toFixed(2)}</td>
                <td>${i.qty}</td>
                <td>${i.total.toFixed(2)}</td>
            </tr>
        `);
    });

    $('#grandTotal').text(total.toFixed(2));
}

// LOAD CUSTOMERS
function loadCustomers() {
    $.get("http://localhost:8080/api/v1/customer", function(res){
        const select = $('#customerSelect');
        select.empty().append('<option value="">Select Customer</option>');

        res.data.forEach(c => { // must use res.data
            select.append(`<option value="${c.id}">${c.id} - ${c.name}</option>`);
        });
    });
}

// LOAD ITEMS
function loadItemDropdown() {
    $.get("http://localhost:8080/api/v1/item", function(res){
        const select = $('#itemSelect');
        select.empty().append('<option value="">Select Item</option>');

        res.data.forEach(item => { // must use res.data
            select.append(`<option value="${item.id}" data-price="${item.price}">
                ${item.id} - ${item.name} - ${item.price.toFixed(2)}
            </option>`);
        });
    });
}
