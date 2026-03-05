package com.example.session08.service.impl;

import com.example.session08.exception.BookAlreadyReturnedException;
import com.example.session08.exception.ResourceNotFoundException;
import com.example.session08.model.dto.borrow.BorrowRequestDto;
import com.example.session08.model.entity.Book;
import com.example.session08.model.entity.Borrow;
import com.example.session08.repository.IBookRepository;
import com.example.session08.repository.IBorrowRepository;
import com.example.session08.service.IBorrowService;
import com.example.session08.util.BorrowStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BorrowServiceImpl implements IBorrowService {
    private final IBorrowRepository borrowRepository;
    private final IBookRepository bookRepository;


    @Override
    public void createBorrow(BorrowRequestDto requestDto) {
        Borrow borrow = new Borrow();
        borrow.setUsername(requestDto.getUsername());
        borrow.setBookId(requestDto.getBookId());
        borrow.setStatus(BorrowStatus.BORROWING);
        Book book = bookRepository.findById(requestDto.getBookId()).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        book.setStock(book.getStock() - 1);
        bookRepository.save(book);
        borrowRepository.save(borrow);
    }

    @Override
    public void returnBorrow(Long id) {
        //Logic 1: Tìm phiếu mượn. Nếu không thấy -> ResourceNotFoundException.
        Borrow result = getBorrowById(id);
        //Logic 2: Kiểm tra status. Nếu đã là RETURNED -> ném BookAlreadyReturnedException (Lỗi 400).
        if (result.getStatus() == BorrowStatus.RETURNED) {
            throw new BookAlreadyReturnedException("Book already returned!");
        }
        //Logic 3: Cập nhật returnDate = LocalDate.now(), status = RETURNED.
        result.setReturnDate(LocalDateTime.now());
        result.setStatus(BorrowStatus.RETURNED);
        //Logic 4: Tăng số lượng tồn kho (stock) của sách lên 1 (Cộng lại sách vào kho).
        long bookId = result.getBookId();
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found!"));
        //save
        bookRepository.save(book);
        borrowRepository.save(result);
    }

    @Override
    public Borrow getBorrowById(Long id) {
        return borrowRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Borrow Not Found"));
    }
}
