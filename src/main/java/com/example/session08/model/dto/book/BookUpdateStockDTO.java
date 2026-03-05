package com.example.session08.model.dto.book;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
public class BookUpdateStockDTO {
    @Min(value = 0, message = "Min 0")
    int stock;
}
