package org.example.slavik.book.model;

import lombok.Getter;

@Getter
public enum BookStatus {
    AVAILABLE("Доступно"),
    UNAVAILABLE("Недоступно");

    private final String description;

    BookStatus(String description) {
        this.description = description;
    }
}
