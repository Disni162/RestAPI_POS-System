package lk.ijse.posbackend.service;

import lk.ijse.posbackend.dto.PlaceOrderDTO;
import lk.ijse.posbackend.dto.OrderDetailDTO;
import lk.ijse.posbackend.entity.PlaceOrder;
import lk.ijse.posbackend.entity.OrderDetail;
import lk.ijse.posbackend.repository.ItemRepository;
import lk.ijse.posbackend.repository.PlaceOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lk.ijse.posbackend.repository.ItemRepository;
import lk.ijse.posbackend.entity.Item;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private PlaceOrderRepository orderRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Transactional
    @Override
    public void placeOrder(PlaceOrderDTO orderDTO) {

        List<OrderDetail> details = orderDTO.getOrderDetails().stream()
                .map(d -> {


                    Item item = itemRepository.findById(d.getItemId())
                            .orElseThrow(() -> new RuntimeException("Item not found"));


                    int newQty = item.getQuantity() - d.getQuantity();

                    if(newQty < 0){
                        throw new RuntimeException("Not enough stock for " + item.getName());
                    }

                    //UPDATE STOCK
                    item.setQuantity(newQty);
                    itemRepository.save(item);

                    return new OrderDetail(
                            d.getItemId(),
                            d.getQuantity(),
                            d.getPrice()
                    );

                }).collect(Collectors.toList());


        PlaceOrder order = new PlaceOrder(
                orderDTO.getOrderId(),
                orderDTO.getCustomerId(),
                orderDTO.getTotal(),
                details
        );

        orderRepository.save(order);
    }


    @Override
    public List<PlaceOrderDTO> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(o -> new PlaceOrderDTO(
                        o.getOrderId(),
                        o.getCustomerId(),
                        o.getTotal(),
                        o.getOrderDetails().stream()
                                .map(d -> new OrderDetailDTO(d.getItemId(), d.getQuantity(), d.getPrice()))
                                .collect(Collectors.toList())
                ))
                .collect(Collectors.toList());
    }
}
