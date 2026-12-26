package com.example.bookcatalog;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

// PagingAndSortingRepository gives paging, CrudRepository gives save, findById and delete
public interface BookRepository
        extends PagingAndSortingRepository<Book, Long>, CrudRepository<Book, Long> {
}
