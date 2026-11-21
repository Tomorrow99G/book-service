package com.example.bookservice.controller;

import com.example.bookservice.dto.BookRequestDto;
import com.example.bookservice.dto.BookResponseDto;
import com.example.bookservice.entity.Book;
import com.example.bookservice.service.BookService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    @GetMapping("/books")
    public List<BookResponseDto> getAllBook(){
        return bookService.getAllBook();
    }

    @GetMapping("/book/{id}")
    public BookResponseDto getBookById(@PathVariable Long id){
        return bookService.getBookById(id);
    }

    @PostMapping("/book")
    public BookResponseDto createBook(@Valid @RequestBody BookRequestDto requestDto){
        return bookService.createBook(requestDto);
    }

    @PutMapping("/book/{id}")
    public BookResponseDto updateBook(@PathVariable Long id, @Valid @RequestBody BookRequestDto dto) {
        return bookService.updateBook(id,dto);
    }

    @DeleteMapping("/book/{id}")
    public void deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
    }



}
