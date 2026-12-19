
package com.studentconnect.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.studentconnect.entity.LostItem;
import com.studentconnect.service.LostItemService;

@RestController
@RequestMapping("/api/lost-items")
@CrossOrigin(origins = "*")
public class LostItemController {

    @Autowired
    private LostItemService lostItemService;

    // 1. Add Lost or Found Item
    @PostMapping
    public ResponseEntity<LostItem> addItem(@RequestBody LostItem item) {

        LostItem savedItem = lostItemService.addItem(item);

        return new ResponseEntity<>(savedItem, HttpStatus.CREATED);
    }

    // 2. Get All Items
    @GetMapping
    public ResponseEntity<List<LostItem>> getAllItems() {

        return ResponseEntity.ok(lostItemService.getAllItems());
    }

    // 3. Get Item By ID
    @GetMapping("/{itemId}")
    public ResponseEntity<LostItem> getItemById(
            @PathVariable Long itemId) {

        LostItem item = lostItemService.getItemById(itemId);

        if (item != null) {
            return ResponseEntity.ok(item);
        }

        return ResponseEntity.notFound().build();
    }

    // 4. Update Item
    @PutMapping("/{itemId}")
    public ResponseEntity<LostItem> updateItem(
            @PathVariable Long itemId,
            @RequestBody LostItem item) {

        LostItem updatedItem =
                lostItemService.updateItem(itemId, item);

        if (updatedItem != null) {
            return ResponseEntity.ok(updatedItem);
        }

        return ResponseEntity.notFound().build();
    }

    // 5. Delete Item
    @DeleteMapping("/{itemId}")
    public ResponseEntity<String> deleteItem(
            @PathVariable Long itemId) {

        String result = lostItemService.deleteItem(itemId);

        if (result.equals("Item deleted successfully!")) {
            return ResponseEntity.ok(result);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
    }

    // 6. Search Item By Name
    @GetMapping("/search/name/{itemName}")
    public ResponseEntity<List<LostItem>> searchByName(
            @PathVariable String itemName) {

        return ResponseEntity.ok(
                lostItemService.searchByName(itemName));
    }

    // 7. Search By Category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<LostItem>> getItemsByCategory(
            @PathVariable String category) {

        return ResponseEntity.ok(
                lostItemService.getItemsByCategory(category));
    }

    // 8. Search By Location
    @GetMapping("/location/{location}")
    public ResponseEntity<List<LostItem>> getItemsByLocation(
            @PathVariable String location) {

        return ResponseEntity.ok(
                lostItemService.getItemsByLocation(location));
    }

    // 9. Filter By Item Type
    @GetMapping("/type/{itemType}")
    public ResponseEntity<List<LostItem>> getItemsByType(
            @PathVariable String itemType) {

        return ResponseEntity.ok(
                lostItemService.getItemsByType(itemType));
    }

    // 10. Filter By Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<LostItem>> getItemsByStatus(
            @PathVariable String status) {

        return ResponseEntity.ok(
                lostItemService.getItemsByStatus(status));
    }

    // 11. Search By Contact Email
    @GetMapping("/contact/{contactEmail}")
    public ResponseEntity<List<LostItem>> getItemsByContactEmail(
            @PathVariable String contactEmail) {

        return ResponseEntity.ok(
                lostItemService.getItemsByContactEmail(contactEmail));
    }
}
