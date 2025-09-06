package com.learnthepath.firstproject.repository;
import com.learnthepath.firstproject.pojo.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Extend JpaRepository to use Spring Data JPA for database operations
@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
    // No need to implement methods for basic CRUD, JpaRepository
}