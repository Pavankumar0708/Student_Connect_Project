
package com.studentconnect.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "lost_items")
public class LostItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;

    private String itemName;

    private String description;

    private String category;

    private String location;

    private LocalDate dateReported;

    private String itemType;

    private String status;

    private String contactName;

    private String contactEmail;

    // Default Constructor
    public LostItem() {
    }

    // Parameterized Constructor
    public LostItem(String itemName, String description,
            String category, String location,
            LocalDate dateReported, String itemType,
            String status, String contactName,
            String contactEmail) {

        this.itemName = itemName;
        this.description = description;
        this.category = category;
        this.location = location;
        this.dateReported = dateReported;
        this.itemType = itemType;
        this.status = status;
        this.contactName = contactName;
        this.contactEmail = contactEmail;
    }

    // Getters and Setters

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDate getDateReported() {
        return dateReported;
    }

    public void setDateReported(LocalDate dateReported) {
        this.dateReported = dateReported;
    }

    public String getItemType() {
        return itemType;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }
}
