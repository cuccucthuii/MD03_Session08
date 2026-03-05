package com.example.session08.validate;

import com.example.session08.repository.IBookRepository;
import com.example.session08.service.IBookService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BookIdValidator implements ConstraintValidator<ExistingBookId, Long> {

    @Autowired
    private IBookRepository bookRepository;

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        // Logic xac thuc du lieu
        if (value == null) {
            return true; // true de cho @NotNull xu ly
        }
        return bookRepository.existsById(value);
    }
}
