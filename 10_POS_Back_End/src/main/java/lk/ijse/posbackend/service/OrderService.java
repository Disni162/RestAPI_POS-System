package lk.ijse.posbackend.service;

import lk.ijse.posbackend.dto.PlaceOrderDTO;
import java.util.List;

public interface OrderService {

    void placeOrder(PlaceOrderDTO orderDTO);

    List<PlaceOrderDTO> getAllOrders();
}
