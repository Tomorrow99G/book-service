package com.example.bookservice;

import com.example.bookservice.dto.BookRequestDto;
import com.example.bookservice.dto.BookResponseDto;
import com.example.bookservice.entity.Book;
import com.example.bookservice.exception.BookAlreadyExistsException;
import com.example.bookservice.exception.BookNotFoundException;
import com.example.bookservice.mapper.BookMapper;
import com.example.bookservice.repository.BookRepository;
import com.example.bookservice.service.BookService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    BookRepository bookRepository;

    @Mock
    BookMapper bookMapper;

    @InjectMocks
    BookService bookService;

    @Test
    void getBookById_whenBookExists_shouldReturnResponseDto(){
        //Arrange
        Long bookId = 1L;
        Book book = new Book();
        BookResponseDto expectedDto = new BookResponseDto(1L, "Title", "Author", 1999);

        //when(...).thenReturn(...)
        when(bookRepository.findById(bookId)).thenReturn(Optional.of(book)); //когда книга найденная по id, верни выбранную книгу
        when(bookMapper.toDto(book)).thenReturn(expectedDto);//когда книга переводится в маппере в дто, верни ожидаемый dto

        //Act тут я пишу метод, который хочу проверить
        BookResponseDto actualDto = bookService.getBookById(bookId);

        //Assert проверяю что ожидаемый результат совпадает с фактическим результатом
        assertEquals(expectedDto, actualDto);
        assertEquals("Title", actualDto.title());
        assertEquals("Author", actualDto.author());
        assertEquals(1999, actualDto.publicationYear());
        verify(bookRepository).findById(bookId);
        verify(bookMapper).toDto(book);
    }

    @Test
    void getBookById_whenBookDoesNotExist_shouldThrowException(){
        Long bookId = 999L;
        when(bookRepository.findById(bookId)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> bookService.getBookById(bookId));
    }

    @Test
    void createBook_whenBookDoesNotExist_shouldSaveAndReturnDto(){
        //Arrange
        BookRequestDto requestDto = new BookRequestDto("title","author",1999);
        Book mappedBook = new Book(null,"title","author",1999 );
        Book savedBook = new Book(2L,"title","author",1999);
        BookResponseDto expectedDto = new BookResponseDto(2L,"title","author",1999);

        when(bookRepository.existsByTitle(requestDto.title())).thenReturn(false);
        when(bookMapper.toEntity(requestDto)).thenReturn(mappedBook);
        when(bookMapper.toDto(savedBook)).thenReturn(expectedDto);
        when(bookRepository.save(mappedBook)).thenReturn(savedBook);

        //Act
        BookResponseDto actualDto = bookService.createBook(requestDto);

        //Assert
        assertEquals(expectedDto,actualDto);
        verify(bookRepository).save(mappedBook);
        verify(bookMapper).toDto(savedBook);
        verify(bookMapper).toEntity(requestDto);
        verify(bookRepository).existsByTitle(requestDto.title());

    }
    @Test
    void createBook_whenBookAlreadyExist_shouldThrowException(){
        BookRequestDto requestDto = new BookRequestDto("title","author",1999);
        when(bookRepository.existsByTitle(requestDto.title())).thenReturn(true);
        assertThrows(BookAlreadyExistsException.class, () -> bookService.createBook(requestDto));
    }

    @Test
    void getAllBook_whenListOfBookAlreadyExist_shouldReturnAllBook(){
        //Arrange
        Book book1 = new Book(3L,"Harry Potter and the Goblet of Fire","J.K.Rowling",2001);
        Book book2 = new Book(4L, "Harry Potter and half-blood prince","J.K.Rowling",2005);
        List<Book> allBook = List.of(book1,book2);

        BookResponseDto dto1 = new BookResponseDto(3L,"Harry Potter and the Goblet of Fire","J.K.Rowling",2001);
        BookResponseDto dto2 = new BookResponseDto(4L, "Harry Potter and half-blood prince","J.K.Rowling",2005);
        List<BookResponseDto> dtoBook = List.of(dto1,dto2);


        when(bookRepository.findAll()).thenReturn(allBook);
        when(bookMapper.toDto(book1)).thenReturn(dto1);
        when(bookMapper.toDto(book2)).thenReturn(dto2);

        //Act
        List<BookResponseDto> actualDto = bookService.getAllBook();

        //Assert
        assertEquals(dtoBook,actualDto);
        verify(bookRepository).findAll();
        verify(bookMapper).toDto(book1);
        verify(bookMapper).toDto(book2);
    }




}
