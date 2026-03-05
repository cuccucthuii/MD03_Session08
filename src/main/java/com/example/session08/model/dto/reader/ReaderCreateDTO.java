package com.example.session08.model.dto.reader;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
public class ReaderCreateDTO {
    @Email
    @NotBlank
    String email;
    @NotBlank
    String fullName;
    @Pattern(regexp = "^(0?)(3[2-9]|5[6|8|9]|7[0|6-9]|8[0-6|8|9]|9[0-4|6-9])[0-9]{7}$")
    String phoneNumber;
    @NotBlank
    String address;
    MultipartFile avatar;
}
