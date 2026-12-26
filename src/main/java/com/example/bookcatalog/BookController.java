package com.example.bookcatalog;

import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository repository;

    public BookController(BookRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@Valid @RequestBody Book book) {
        return repository.save(book);
    }

    @GetMapping
    public PagedModel<Book> getAll(@PageableDefault(size = 5, sort = "id") Pageable pageable) {
        return new PagedModel<>(repository.findAll(pageable));
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable("id") Long id) {
        return find(id);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable("id") Long id, @Valid @RequestBody Book input) {
        Book book = find(id);
        book.setTitle(input.getTitle());
        book.setAuthor(input.getAuthor());
        book.setIsbn(input.getIsbn());
        return repository.save(book);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        repository.delete(find(id));
    }

    private Book find(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));
    }
}
