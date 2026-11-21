package com.example.bookservice.mapper;

import com.example.bookservice.dto.BookRequestDto;
import com.example.bookservice.dto.BookResponseDto;
import com.example.bookservice.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public Book toEntity(BookRequestDto bookRequestDto){
        if(bookRequestDto == null){
            return null;
        }

        Book book = new Book();
        book.setTitle(bookRequestDto.title());
        book.setAuthor(bookRequestDto.author());
        book.setPublicationYear(bookRequestDto.publicationYear());

        return book;
    }

    public BookResponseDto toDto(Book book){
        if(book == null){
            return null;
        }

        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPublicationYear()
        );
    }

}
