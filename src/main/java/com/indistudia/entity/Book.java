package com.indistudia.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final LocalDateTime publishedDate;
    private final Long ownerId;
}
