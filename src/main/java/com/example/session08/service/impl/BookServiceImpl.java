package com.example.session08.service.impl;

import com.example.session08.exception.ResourceNotFoundException;
import com.example.session08.mapper.BookMapper;
import com.example.session08.model.dto.book.BookCreateDto;
import com.example.session08.model.dto.book.BookResponseDto;
import com.example.session08.model.dto.book.BookUpdateStockDTO;
import com.example.session08.model.entity.Book;
import com.example.session08.repository.IBookRepository;
import com.example.session08.service.IBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
public class BookServiceImpl implements IBookService {

    @Autowired
    private IBookRepository bookRepository;
    @Autowired
    BookMapper bookMapper;

    // Url file upload
    private static final String UPLOAD_DIR = System.getProperty("user.dir") + "/upload/";

    @Override
    public BookResponseDto createBook(BookCreateDto dto) {
        // validate file
        MultipartFile file = dto.getCoverUrl();
        if (file.isEmpty() || file == null) {
            throw new RuntimeException("Cover url is empty");
        }
        Book save;
        try {
            //Tao ten file unique
            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            //Tao thu muc neu chua ton tai
            File destinationFile = new File(UPLOAD_DIR + fileName);
            if (!destinationFile.getParentFile().exists()) {
                destinationFile.getParentFile().mkdirs();
            }
            // Luu file vao upload
            file.transferTo(destinationFile);
            // Map DTO -> Entity
            Book book = new Book();
            book.setTitle(dto.getTitle());
            book.setAuthor(dto.getAuthor());
            book.setStock(dto.getStock());
            book.setCoverUrl(fileName);
            // Save DB
            save = bookRepository.save(book);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload cover url");
        }
        return bookMapper.toDto(save);
//        return new BookResponseDto(
//                save.getId(),
//                save.getTitle(),
//                save.getAuthor(),
//                save.getStock(),
//                save.getCoverUrl()
//        );
    }

    @Override
    public BookResponseDto updateBook(BookUpdateStockDTO dto, Long id) {
        Book result = bookRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Book not found"));
        result.setStock(dto.getStock());
        bookRepository.save(result);

        return bookMapper.toDto(result);
    }

    @Override
    public BookResponseDto getBookById(Long id) {
        Book result = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        return bookMapper.toDto(result);
    }

    @Override
    public boolean existsById(Long id) {
        Book result = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        return bookRepository.existsById(id);
    }
}
