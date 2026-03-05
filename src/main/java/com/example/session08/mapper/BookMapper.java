package com.example.session08.mapper;

import com.example.session08.model.dto.book.BookResponseDto;
import com.example.session08.model.entity.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {

    BookResponseDto toDto(Book book);
}
