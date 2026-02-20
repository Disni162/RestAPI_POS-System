package lk.ijse.posbackend.controller;

import jakarta.validation.Valid;
import lk.ijse.posbackend.dto.PlaceOrderDTO;
import lk.ijse.posbackend.service.OrderService;
import lk.ijse.posbackend.util.APIResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/order")
public class PlaceorderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<APIResponse<String>> placeOrder(@RequestBody @Valid PlaceOrderDTO orderDTO) {
        orderService.placeOrder(orderDTO);
        return new ResponseEntity<>(new APIResponse<>(201,"Order Saved",null),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<PlaceOrderDTO>>> getAllOrders() {

        List<PlaceOrderDTO> orders = orderService.getAllOrders();

        return new ResponseEntity<>(
                new APIResponse<>(200, "Orders Fetched Successfully", orders),
                HttpStatus.OK
        );
    }

}
