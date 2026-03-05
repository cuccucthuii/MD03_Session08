package com.example.session08.repository;

import com.example.session08.model.entity.Reader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IReaderRepository extends JpaRepository<Reader, Long> {
    boolean existsReaderByEmail(String email);
}
