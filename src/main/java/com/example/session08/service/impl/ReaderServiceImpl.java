package com.example.session08.service.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.session08.exception.EmailAlreadyExistException;
import com.example.session08.mapper.ReaderMapper;
import com.example.session08.model.dto.reader.ReaderCreateDTO;
import com.example.session08.model.dto.reader.ReaderResponseDto;
import com.example.session08.model.entity.Reader;
import com.example.session08.repository.IReaderRepository;
import com.example.session08.service.IReaderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ReaderServiceImpl implements IReaderService {
    private final Cloudinary cloudinary;
    private final IReaderRepository readerRepository;
    private final ReaderMapper readerMapper;

    @Override
    public ReaderResponseDto createReader(ReaderCreateDTO request) throws EmailAlreadyExistException, IOException {
        //Kiểm tra email đã tồn tại chưa (nếu có -> ném ngoại lệ)
        if (readerRepository.existsReaderByEmail(request.getEmail())) {
            throw new EmailAlreadyExistException("Email already exists");
        }
        //Kiểm tra file người dùng có gửi file ảnh lên hay không
        // và chỉ nhận file có đuôi png ,jpg , jpeg
        // (nếu file gửi lên không hợp lệ thì hiển thị lỗi).
        MultipartFile file = request.getAvatar();
        String fileName = file.getOriginalFilename();
        if (fileName == null) {
            throw new NullPointerException("File name is null");
        }
        if (!fileName.endsWith(".png")
        && !fileName.endsWith(".jpg")
        && !fileName.endsWith(".jpeg")){
            throw new RuntimeException("File extension not supported");
        }
        //Gọi hàm của Cloudinary để upload dto.getAvatarFile().
        Map uploadResult = cloudinary.uploader().upload(
                file.getBytes(),
                ObjectUtils.emptyMap()
        );
        //Lấy kết quả trả về là một Map, trích xuất lấy url (String).
        String url = uploadResult.get("url").toString();
        //Tạo đối tượng Reader từ DTO.
        //Gán reader.setAvatar(url).
        Reader reader = Reader.builder()
                .email(request.getEmail())
                .fullName(request.getFullName())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .avatar(url)
                .build();
        //Lưu Reader vào Database.
        readerRepository.save(reader);
        return readerMapper.toDto(reader);
    }
}
