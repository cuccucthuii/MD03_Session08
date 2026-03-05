package com.example.session08.service;

import com.example.session08.model.dto.borrow.BorrowRequestDto;
import com.example.session08.model.dto.borrow.BorrowTicketRequest;
import com.example.session08.model.entity.Borrow;

public interface IBorrowService {
    void createBorrow(BorrowRequestDto requestDto);

    void returnBorrow(Long id);

    Borrow getBorrowById(Long id);
}
