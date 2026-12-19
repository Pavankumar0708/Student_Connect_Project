
package com.studentconnect.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studentconnect.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByBookNameContainingIgnoreCase(String bookName);

    List<Book> findByAuthorContainingIgnoreCase(String author);

    List<Book> findBySubjectIgnoreCase(String subject);

    List<Book> findByDepartmentIgnoreCase(String department);

    List<Book> findBySemester(String semester);

    List<Book> findByConditionIgnoreCase(String condition);

    List<Book> findByExchangeTypeIgnoreCase(String exchangeType);

    List<Book> findByOwnerEmail(String ownerEmail);
}

