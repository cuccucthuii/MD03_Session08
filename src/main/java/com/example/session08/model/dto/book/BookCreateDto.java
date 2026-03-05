package com.example.session08.model.dto.book;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookCreateDto {
    String title;
    String author;
    int stock;
    MultipartFile coverUrl;
}
