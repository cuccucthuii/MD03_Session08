package com.example.session08.service;

import com.example.session08.model.dto.book.BookCreateDto;
import com.example.session08.model.dto.book.BookResponseDto;
import com.example.session08.model.dto.book.BookUpdateStockDTO;
import com.example.session08.model.entity.Book;

public interface IBookService {
    BookResponseDto createBook(BookCreateDto dto);

    BookResponseDto updateBook(BookUpdateStockDTO dto, Long id);

    BookResponseDto getBookById(Long id);

    boolean existsById(Long id);
}
