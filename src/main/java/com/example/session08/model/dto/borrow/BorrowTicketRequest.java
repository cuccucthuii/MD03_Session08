package com.example.session08.model.dto.borrow;

import com.example.session08.util.BorrowStatus;
import com.example.session08.validate.ExistingBookId;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class BorrowTicketRequest {
    @NotBlank
    String username;
    @NotNull
    @ExistingBookId
    long bookId;
    @Enumerated(EnumType.STRING)
    BorrowStatus status;
    LocalDateTime returnDate;
}
