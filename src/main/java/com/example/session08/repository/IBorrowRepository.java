package com.example.session08.repository;

import com.example.session08.model.entity.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IBorrowRepository extends JpaRepository<Borrow, Long> {
}
