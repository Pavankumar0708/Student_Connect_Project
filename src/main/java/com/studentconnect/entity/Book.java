
package com.studentconnect.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookId;

    private String bookName;
    private String author;
    private String subject;
    private String department;
    private String semester;
    @Column(name = "book_condition")
    private String condition;
    private String exchangeType;
    private String price;
    private String ownerName;
    private String ownerEmail;
    private String contactNumber;

    public Book() {
    }

    public Book(Long bookId, String bookName, String author,
            String subject, String department, String semester,
            String condition, String exchangeType, String price,
            String ownerName, String ownerEmail, String contactNumber) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.subject = subject;
        this.department = department;
        this.semester = semester;
        this.condition = condition;
        this.exchangeType = exchangeType;
        this.price = price;
        this.ownerName = ownerName;
        this.ownerEmail = ownerEmail;
        this.contactNumber = contactNumber;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getExchangeType() {
        return exchangeType;
    }

    public void setExchangeType(String exchangeType) {
        this.exchangeType = exchangeType;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerEmail() {
        return ownerEmail;
    }

    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
}
