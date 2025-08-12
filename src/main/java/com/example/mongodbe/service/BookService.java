package com.example.mongodbe.service;

import com.example.mongodbe.dto.BookDto;
import com.example.mongodbe.exception.ResourceNotFoundException;
import com.example.mongodbe.mapper.BookMapper;
import com.example.mongodbe.model.Book;
import com.example.mongodbe.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {
    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public List<BookDto> findAll() {
        return repo.findAll().stream().map(BookMapper::toDto).collect(Collectors.toList());
    }

    public BookDto findById(String id) {
        Book book = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        return BookMapper.toDto(book);
    }

    public BookDto create(BookDto dto) {
        Book entity = BookMapper.toEntity(dto);
        entity.setId(null); // ensure new
        Book saved = repo.save(entity);
        return BookMapper.toDto(saved);
    }

    public BookDto update(String id, BookDto dto) {
        Book existingBook = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        existingBook.setTitle(dto.getTitle());
        existingBook.setAuthor(dto.getAuthor());
        existingBook.setPublishedDate(dto.getPublishedDate());
        existingBook.setPrice(dto.getPrice());
        Book savedBook = repo.save(existingBook);
        return BookMapper.toDto(savedBook);
    }

    public void delete(String id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Book not found with id: " + id);
        repo.deleteById(id);
    }
}
