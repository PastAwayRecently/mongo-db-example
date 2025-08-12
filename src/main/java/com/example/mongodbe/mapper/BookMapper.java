package com.example.mongodbe.mapper;

import com.example.mongodbe.dto.BookDto;
import com.example.mongodbe.model.Book;

public class BookMapper {
    public static BookDto toDto(Book b) {
        if (b == null) return null;
        return BookDto.builder()
                .id(b.getId())
                .title(b.getTitle())
                .author(b.getAuthor())
                .publishedDate(b.getPublishedDate())
                .price(b.getPrice()).build();

    }

    public static Book toEntity(BookDto d) {
        if (d == null) return null;
        return Book.builder()
                .id(d.getId())
                .title(d.getTitle())
                .author(d.getAuthor())
                .publishedDate(d.getPublishedDate())
                .price(d.getPrice())
                .build();
    }
}
