package com.example.session08.model.dto.borrow;

import com.example.session08.validate.ExistingBookId;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BorrowRequestDto {
    @NotBlank
    String username;
    @NotNull
    @ExistingBookId
    long bookId;
}
