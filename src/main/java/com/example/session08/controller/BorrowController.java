package com.example.session08.controller;

import com.example.session08.model.dto.borrow.BorrowRequestDto;
import com.example.session08.model.dto.borrow.BorrowTicketRequest;
import com.example.session08.service.IBorrowService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/borrows")
public class BorrowController {
    @Autowired
    private IBorrowService borrowService;

    @PostMapping
    public ResponseEntity<?> createBorrow(@Valid @RequestBody BorrowRequestDto request) {
        borrowService.createBorrow(request);
        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    @PatchMapping("/{id}/return")
    public ResponseEntity<?> returnBorrow(@PathVariable Long id) {
        borrowService.returnBorrow(id);
        return new ResponseEntity<>("Return success!", HttpStatus.OK);
    }

}
