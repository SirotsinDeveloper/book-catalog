package org.example.slavik.book.model.dto;


import lombok.Getter;
import lombok.Setter;
import org.example.slavik.book.model.BookStatus;

@Getter
@Setter
public class BookUpdateDto {
    private BookStatus bookStatus;

    public BookUpdateDto(BookStatus bookStatus) {
        this.bookStatus = bookStatus;
    }
}
