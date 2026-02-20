package lk.ijse.posbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.util.List;

public class PlaceOrderDTO {

    @NotBlank(message = "Order ID cannot be empty")
    @Pattern(regexp = "^O\\d{3,}$", message = "Order ID must be like O001")
    private String orderId;

    @NotBlank(message = "Customer ID cannot be empty")
    @Pattern(regexp = "^C\\d{3,}$", message = "Customer ID must be like C001")
    private String customerId;

    @Positive(message = "Total must be greater than 0")
    private double total;
    private List<OrderDetailDTO> orderDetails;

    public PlaceOrderDTO() {}

    public PlaceOrderDTO(String orderId, String customerId, double total, List<OrderDetailDTO> orderDetails) {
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

    public List<OrderDetailDTO> getOrderDetails() { return orderDetails; }
    public void setOrderDetails(List<OrderDetailDTO> orderDetails) { this.orderDetails = orderDetails; }
}

