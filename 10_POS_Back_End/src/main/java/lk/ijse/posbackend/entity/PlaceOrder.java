package lk.ijse.posbackend.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "place_order")
public class PlaceOrder {

    @Id
    private String orderId;

    private String customerId;

    private double total;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_id")
    private List<OrderDetail> orderDetails;

    public PlaceOrder() {}

    public PlaceOrder(String orderId, String customerId, double total, List<OrderDetail> orderDetails) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.total = total;
        this.orderDetails = orderDetails;
    }


    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public List<OrderDetail> getOrderDetails() { return orderDetails; }
    public void setOrderDetails(List<OrderDetail> orderDetails) { this.orderDetails = orderDetails; }
}
