
package com.example.studentmarkmanagement.controller;

import com.example.studentmarkmanagement.entity.StudentMark;
import com.example.studentmarkmanagement.service.MarkService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/marks")
@CrossOrigin(origins = "*")
public class MarkController {

    @Autowired
    private MarkService markService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentMark addMark(@Valid @RequestBody StudentMark mark) {
        return markService.saveMark(mark);
    }

    @GetMapping
    public List<StudentMark> getAllMarks() {
        return markService.getAllMarks();
    }

    @GetMapping("/{studentId}")
    public StudentMark getMarkById(@PathVariable Integer studentId) {
        return markService.getMarkById(studentId);
    }

    @PutMapping("/{studentId}")
    public StudentMark updateMark(
            @PathVariable Integer studentId,
            @Valid @RequestBody StudentMark mark) {
        return markService.updateMark(studentId, mark);
    }

    @DeleteMapping("/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMark(@PathVariable Integer studentId) {
        markService.deleteMark(studentId);
    }

    @GetMapping("/reports/threshold")
    public List<StudentMark> getMarksByThreshold(
            @RequestParam Integer minMarks) {
        return markService.getMarksByThreshold(minMarks);
    }

    @GetMapping("/reports/subject")
    public List<StudentMark> getMarksBySubject(
            @RequestParam String subject) {
        return markService.getMarksBySubject(subject);
    }

    @GetMapping("/reports/top")
    public List<StudentMark> getTopMarks(
            @RequestParam(defaultValue = "3") int limit) {
        return markService.getTopMarks(limit);
    }
}
