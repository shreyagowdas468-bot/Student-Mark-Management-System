package com.example.studentmarkmanagement.repository;

import com.example.studentmarkmanagement.entity.StudentMark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface MarkRepository extends JpaRepository<StudentMark, Integer> {

    List<StudentMark> findByMarksGreaterThanEqual(Integer minMarks);

    List<StudentMark> findBySubjectIgnoreCase(String subject);

    List<StudentMark> findByOrderByMarksDesc(Pageable pageable);
}