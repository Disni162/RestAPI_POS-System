package lk.ijse.posbackend.service;

import lk.ijse.posbackend.dto.ItemDTO;
import lk.ijse.posbackend.entity.Item;
import lk.ijse.posbackend.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Override
    public void saveItem(ItemDTO itemDTO) {
        // Generate new item ID
        String newId = generateItemId();

        // Map DTO to entity
        Item item = new Item(newId, itemDTO.getName(), itemDTO.getPrice(), itemDTO.getQuantity());

        // Save to DB
        itemRepository.save(item);
    }

    @Override
    public void updateItem(ItemDTO itemDTO) {
        // Fetch existing item from DB
        Item existingItem = itemRepository.findById(itemDTO.getId())
                .orElseThrow(() -> new RuntimeException("Item not found with ID: " + itemDTO.getId()));

        // Update its fields
        existingItem.setName(itemDTO.getName());
        existingItem.setPrice(itemDTO.getPrice());
        existingItem.setQuantity(itemDTO.getQuantity());

        // Save the updated entity
        itemRepository.save(existingItem);
    }


    @Override
    public void deleteItem(String id) {
        itemRepository.deleteById(id);
    }


    @Override
    public List<ItemDTO> getAllItems() {
        List<Item> items = itemRepository.findAll();
        return items.stream()
                .map(i -> new ItemDTO(i.getId(), i.getName(), i.getPrice(), i.getQuantity()))
                .toList();
    }

    @Override
    public ItemDTO getItemById(String id) {
        return itemRepository.findById(id)
                .map(i -> new ItemDTO(i.getId(), i.getName(), i.getPrice(), i.getQuantity()))
                .orElse(null);
    }


    //  generate IDs like I001, I002
    private String generateItemId() {
        String lastId = itemRepository.getLastItemId();
        if (lastId != null) {
            int num = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("I%03d", num);
        }
        return "I001";
    }


}
