package lk.ijse.posbackend.repository;

import lk.ijse.posbackend.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ItemRepository extends JpaRepository<Item, String> {

    @Query(value="SELECT id FROM item ORDER BY id DESC LIMIT 1", nativeQuery=true)
    String getLastItemId();
}

