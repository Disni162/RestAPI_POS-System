package lk.ijse.posbackend.dto;

import jakarta.validation.constraints.*;

public class ItemDTO {

        @NotNull(message = "Item ID is mandatory")
        private String id;

        @NotBlank
        @Pattern(regexp = "^[a-zA-Z\\s]+$",message = "Item name is Incorrect")
        private String name;

        @NotNull(message = "Price cannot be null")
        @Positive(message = "Price must be greater than 0")
        private double price;

        @Min(value = 0, message = "Quantity cannot be negative")
        private int quantity;

        public ItemDTO() {}

        public ItemDTO(String id, String name, double price, int quantity) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        public String getId() {
            return id;
        }
        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }
        public void setPrice(double price) {
            this.price = price;
        }

        public int getQuantity() {
            return quantity;
        }
        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        @Override
        public String toString() {
            return "ItemDTO{" +
                    "id='" + id + '\'' +
                    ", name='" + name + '\'' +
                    ", price=" + price +
                    ", quantity=" + quantity +
                    '}';
        }
    }


