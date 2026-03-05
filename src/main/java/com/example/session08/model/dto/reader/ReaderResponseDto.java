package com.example.session08.model.dto.reader;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReaderResponseDto {
    Long id;
    String email;
    String fullName;
    String phoneNumber;
    String address;
    String avatar;
}
