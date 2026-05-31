package com.decodelabs.gradecalc.model;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "student_marks")
public class StudentMark {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // This links back to the specific Student it belongs to
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    private String subjectName;
    private int marksObtained;

    // Default Constructor (Required by JPA)
    public StudentMark() {}

    public StudentMark(String subjectName, int marksObtained) {
        this.subjectName = subjectName;
        this.marksObtained = marksObtained;
    }

    // --- Getters and Setters ---
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public int getMarksObtained() { return marksObtained; }
    public void setMarksObtained(int marksObtained) { this.marksObtained = marksObtained; }
}