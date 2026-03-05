package com.example.session08.controller;

import com.example.session08.exception.EmailAlreadyExistException;
import com.example.session08.model.dto.reader.ReaderCreateDTO;
import com.example.session08.model.dto.reader.ReaderResponseDto;
import com.example.session08.service.IReaderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/readers")
public class ReaderController {
    @Autowired
    private IReaderService readerService;

    @PostMapping
    public ResponseEntity<ReaderResponseDto> createReader(@Valid @ModelAttribute ReaderCreateDTO request) throws IOException, EmailAlreadyExistException {
        ReaderResponseDto responseDto = readerService.createReader(request);
        return new ResponseEntity<>(responseDto, HttpStatus.OK); //201
    }
}
