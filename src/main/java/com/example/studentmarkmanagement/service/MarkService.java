
package com.example.studentmarkmanagement.service;

import com.example.studentmarkmanagement.entity.StudentMark;
import com.example.studentmarkmanagement.repository.MarkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarkService {

    @Autowired
    private MarkRepository markRepository;

    public StudentMark saveMark(StudentMark mark) {
        return markRepository.save(mark);
    }

    public List<StudentMark> getAllMarks() {
        return markRepository.findAll();
    }

    public StudentMark getMarkById(Integer id) {
        return markRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student mark not found"));
    }

    public StudentMark updateMark(Integer id, StudentMark mark) {
        StudentMark existingMark = getMarkById(id);

        existingMark.setStudentName(mark.getStudentName());
        existingMark.setSubject(mark.getSubject());
        existingMark.setMarks(mark.getMarks());
        existingMark.setExamDate(mark.getExamDate());

        return markRepository.save(existingMark);
    }

    public void deleteMark(Integer id) {
        StudentMark mark = getMarkById(id);
        markRepository.delete(mark);
    }

    public List<StudentMark> getMarksByThreshold(Integer minMarks) {
        return markRepository.findByMarksGreaterThanEqual(minMarks);
    }

    public List<StudentMark> getMarksBySubject(String subject) {
        return markRepository.findBySubjectIgnoreCase(subject);
    }

    public List<StudentMark> getTopMarks(int limit) {
        return markRepository.findByOrderByMarksDesc(
                PageRequest.of(0, limit));
    }
}
