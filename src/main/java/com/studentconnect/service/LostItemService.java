
package com.studentconnect.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentconnect.entity.LostItem;
import com.studentconnect.repository.LostItemRepository;

@Service
public class LostItemService {

    @Autowired
    private LostItemRepository lostItemRepository;

    // 1. Add Lost or Found Item
    public LostItem addItem(LostItem item) {
        return lostItemRepository.save(item);
    }

    // 2. Get All Items
    public List<LostItem> getAllItems() {
        return lostItemRepository.findAll();
    }

    // 3. Get Item By ID
    public LostItem getItemById(Long itemId) {
        return lostItemRepository.findById(itemId)
                .orElse(null);
    }

    // 4. Update Item
    public LostItem updateItem(Long itemId, LostItem item) {

        LostItem existingItem = lostItemRepository
                .findById(itemId)
                .orElse(null);

        if (existingItem != null) {

            existingItem.setItemName(item.getItemName());
            existingItem.setDescription(item.getDescription());
            existingItem.setCategory(item.getCategory());
            existingItem.setLocation(item.getLocation());
            existingItem.setDateReported(item.getDateReported());
            existingItem.setItemType(item.getItemType());
            existingItem.setStatus(item.getStatus());
            existingItem.setContactName(item.getContactName());
            existingItem.setContactEmail(item.getContactEmail());

            return lostItemRepository.save(existingItem);
        }

        return null;
    }

    // 5. Delete Item
    public String deleteItem(Long itemId) {

        if (lostItemRepository.existsById(itemId)) {

            lostItemRepository.deleteById(itemId);

            return "Item deleted successfully!";
        }

        return "Item not found!";
    }

    // 6. Search Item By Name
    public List<LostItem> searchByName(String itemName) {
        return lostItemRepository
                .findByItemNameContainingIgnoreCase(itemName);
    }

    // 7. Search By Category
    public List<LostItem> getItemsByCategory(String category) {
        return lostItemRepository.findByCategory(category);
    }

    // 8. Search By Location
    public List<LostItem> getItemsByLocation(String location) {
        return lostItemRepository
                .findByLocationContainingIgnoreCase(location);
    }

    // 9. Filter By Item Type
    public List<LostItem> getItemsByType(String itemType) {
        return lostItemRepository.findByItemTypeIgnoreCase(itemType);
    }

    // 10. Filter By Status
    public List<LostItem> getItemsByStatus(String status) {
        return lostItemRepository.findByStatusIgnoreCase(status);
    }

    // 11. Search By Contact Email
    public List<LostItem> getItemsByContactEmail(String contactEmail) {
        return lostItemRepository.findByContactEmail(contactEmail);
    }
}
