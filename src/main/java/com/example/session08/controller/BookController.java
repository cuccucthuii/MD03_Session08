package com.example.session08.controller;

import com.example.session08.model.dto.book.BookCreateDto;
import com.example.session08.model.dto.book.BookResponseDto;
import com.example.session08.model.dto.book.BookUpdateStockDTO;
import com.example.session08.model.entity.Book;
import com.example.session08.service.IBookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    @Autowired
    private IBookService bookService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<BookResponseDto> createBook(@ModelAttribute BookCreateDto dto) {
        BookResponseDto book = bookService.createBook(dto);
        return ResponseEntity.ok(book);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BookResponseDto> updateStockBook(@PathVariable Long id, @Valid @RequestBody BookUpdateStockDTO dto) {
        BookResponseDto result = bookService.updateBook(dto, id);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBookById(@PathVariable Long id) {
        BookResponseDto result = bookService.getBookById(id);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
