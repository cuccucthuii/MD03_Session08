package com.example.session08.mapper;

import com.example.session08.model.dto.reader.ReaderResponseDto;
import com.example.session08.model.entity.Reader;
import org.mapstruct.Mapper;
import org.springframework.web.bind.annotation.Mapping;

@Mapper(componentModel = "spring")
public interface ReaderMapper {
    ReaderResponseDto toDto(Reader reader);
}
