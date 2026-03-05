package com.example.session08.service;

import com.example.session08.exception.EmailAlreadyExistException;
import com.example.session08.model.dto.reader.ReaderCreateDTO;
import com.example.session08.model.dto.reader.ReaderResponseDto;

import java.io.IOException;

public interface IReaderService {
    ReaderResponseDto createReader(ReaderCreateDTO request) throws EmailAlreadyExistException, IOException;
}
