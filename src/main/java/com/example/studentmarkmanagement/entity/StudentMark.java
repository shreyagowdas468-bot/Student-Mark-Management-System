
package com.example.studentmarkmanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "StudentMarks")
public class StudentMark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "StudentID")
    private Integer studentId;

    @NotBlank(message = "USN is required")
    @Size(max = 20)
    @Column(name = "USN", length = 20)
    private String usn;

    @NotBlank(message = "Student name is required")
    @Size(max = 100)
    @Column(name = "StudentName", nullable = false, length = 100)
    private String studentName;

    @NotBlank(message = "Subject is required")
    @Size(max = 50)
    @Column(name = "Subject", nullable = false, length = 50)
    private String subject;

    @NotNull(message = "Marks are required")
    @Min(0)
    @Max(100)
    @Column(name = "Marks", nullable = false)
    private Integer marks;

    @NotNull(message = "Exam date is required")
    @Column(name = "ExamDate", nullable = false)
    private LocalDate examDate;

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public String getUsn() {
        return usn;
    }

    public void setUsn(String usn) {
        this.usn = usn;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Integer getMarks() {
        return marks;
    }

    public void setMarks(Integer marks) {
        this.marks = marks;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public void setExamDate(LocalDate examDate) {
        this.examDate = examDate;
    }
}
