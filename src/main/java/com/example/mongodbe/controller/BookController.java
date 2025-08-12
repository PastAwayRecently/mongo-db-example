package com.example.mongodbe.controller;

import com.example.mongodbe.dto.BookDto;
import com.example.mongodbe.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<BookDto> list() {
        return bookService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDto> get(@PathVariable String id) {
        return ResponseEntity.ok(bookService.findById(id));
    }

    @PostMapping
    public ResponseEntity<BookDto> create(@Valid @RequestBody BookDto dto, UriComponentsBuilder uriBuilder) {
        BookDto createdBook = bookService.create(dto);
        URI uri = uriBuilder.path("/api/books/{id}").buildAndExpand(createdBook.getId()).toUri();
        return ResponseEntity.created(uri).body(createdBook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDto> update(@PathVariable String id, @Valid @RequestBody BookDto dto) {
        return ResponseEntity.ok(bookService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
