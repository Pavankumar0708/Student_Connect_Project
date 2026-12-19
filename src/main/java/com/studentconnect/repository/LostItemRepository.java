
package com.studentconnect.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studentconnect.entity.LostItem;

@Repository
public interface LostItemRepository extends JpaRepository<LostItem, Long> {

    // Search item by name
    List<LostItem> findByItemNameContainingIgnoreCase(String itemName);

    // Search item by category
    List<LostItem> findByCategory(String category);

    // Search item by location
    List<LostItem> findByLocationContainingIgnoreCase(String location);

    // Search items by type (LOST or FOUND)
    List<LostItem> findByItemTypeIgnoreCase(String itemType);

    // Search items by status
    List<LostItem> findByStatusIgnoreCase(String status);

    // Search items by contact email
    List<LostItem> findByContactEmail(String contactEmail);
}
