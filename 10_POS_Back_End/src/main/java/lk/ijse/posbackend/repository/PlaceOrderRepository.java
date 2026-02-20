package lk.ijse.posbackend.repository;

import lk.ijse.posbackend.entity.PlaceOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlaceOrderRepository extends JpaRepository<PlaceOrder, String> {
}
