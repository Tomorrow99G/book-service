package com.example.bookservice.service;


import com.example.bookservice.dto.BookRequestDto;
import com.example.bookservice.dto.BookResponseDto;
import com.example.bookservice.entity.Book;
import com.example.bookservice.exception.BookAlreadyExistsException;
import com.example.bookservice.exception.BookNotFoundException;
import com.example.bookservice.mapper.BookMapper;
import com.example.bookservice.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

//В этом классе мы работаем с репозиторием и с маппером?

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, BookMapper bookMapper){
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    //CREATE AND SAVE.
    public BookResponseDto createBook(BookRequestDto requestDto){
        if(bookRepository.existsByTitle(requestDto.title())){
            throw new BookAlreadyExistsException("Book already exists!");
        }

        Book book = bookMapper.toEntity(requestDto);
        Book savedBook = bookRepository.save(book);

        return bookMapper.toDto(savedBook);

    }

    //READ all.  from BD to user. BD,Entity,Mapper,DTO,user

    public List<BookResponseDto> getAllBook(){
        return bookRepository.findAll().stream()
                .map(bookMapper::toDto)
                .toList();
    }

    //READ BY ID
    public BookResponseDto getBookById(Long id){
        Book book = bookRepository.findById(id)
                .orElseThrow(()-> new BookNotFoundException("Book not found"));
        return bookMapper.toDto(book);
    }

    //UPDATE
    public BookResponseDto updateBook(Long id, BookRequestDto dto){
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found"));

        book.setTitle(dto.title());
        book.setAuthor(dto.author());
        book.setPublicationYear(dto.publicationYear());

        Book savedBook = bookRepository.save(book);
        return bookMapper.toDto(savedBook);
    }

    //DELETE
    public void deleteBook(Long id){
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found"));
        bookRepository.delete(book);


    }
}
