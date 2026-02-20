package lk.ijse.posbackend.controller;

import jakarta.validation.Valid;
import lk.ijse.posbackend.dto.ItemDTO;
import lk.ijse.posbackend.service.ItemServiceImpl;
import lk.ijse.posbackend.util.APIResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/item")
public class ItemController {

    @Autowired
    private ItemServiceImpl itemService;

    // SAVE
    @PostMapping
    public ResponseEntity<APIResponse<String>> saveItem(@RequestBody @Valid ItemDTO itemDTO) {
        System.out.println(itemDTO.toString());
        itemService.saveItem(itemDTO);
        return new ResponseEntity<>(new APIResponse<>(201,"Item Saved",null),
                HttpStatus.CREATED);
    }

    // UPDATE
    @PutMapping
    public ResponseEntity<APIResponse<String>> updateItem(@RequestBody ItemDTO itemDTO) {
        System.out.println(itemDTO.toString());
        itemService.updateItem(itemDTO);
        return new ResponseEntity<>(new APIResponse<>(201,"Item Update",null),
                HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deleteItem(@PathVariable String id) {
        itemService.deleteItem(id);
        return new ResponseEntity<>(new APIResponse<>(201,"Item Delete",null),
                HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<APIResponse<List<ItemDTO>>> getAllItems() {

        List<ItemDTO> items = itemService.getAllItems();

        return new ResponseEntity<>(
                new APIResponse<>(200, "Item List Fetched", items),
                HttpStatus.OK
        );
    }


    // GET BY ID (Optional but useful)
//    @GetMapping("/{id}")
//    public ItemDTO getItem(@PathVariable String id) {
//        return itemService.getItem(id);
//    }
}
