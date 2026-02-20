package lk.ijse.posbackend.dto;

public class OrderDetailDTO {
    private String itemId;
    private int quantity;
    private double price;

    public OrderDetailDTO() {}

    public OrderDetailDTO(String itemId, int quantity, double price) {
        this.itemId = itemId;
        this.quantity = quantity;
        this.price = price;
    }

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
