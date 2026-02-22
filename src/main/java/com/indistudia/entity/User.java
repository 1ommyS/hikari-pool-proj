package com.indistudia.entity;

import lombok.Data;

import java.util.List;

@Data
public class User {
    private final Long id;
    private final String username;
    private final String name;

    private final List<Book> books;
}
