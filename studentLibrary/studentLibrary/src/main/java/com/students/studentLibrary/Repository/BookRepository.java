package com.students.studentLibrary.Repository;

import com.students.studentLibrary.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

}

