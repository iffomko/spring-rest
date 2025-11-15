package com.iffomko.springrest.repository;

import com.iffomko.springrest.entity.Book;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(path = "books", collectionResourceRel = "books")
public interface BookRepository extends CrudRepository<Book, Long> {

    List<Book> findByAuthor(@Param("author") String author);

    List<Book> findByYear(@Param("year") Integer year);

    List<Book> findByTitleContainingIgnoreCase(@Param("title") String title);

    List<Book> findByYearGreaterThan(@Param("year") Integer year);
}