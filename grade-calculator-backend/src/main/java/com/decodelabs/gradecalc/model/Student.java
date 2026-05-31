package com.decodelabs.gradecalc.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<StudentMark> marks = new ArrayList<>();

    public Student() {}

    public Student(String name) {
        this.name = name;
    }

    public void addMark(StudentMark mark) {
        marks.add(mark);
        mark.setStudent(this);
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public List<StudentMark> getMarks() { return marks; }
    public void setMarks(List<StudentMark> marks) { this.marks = marks; }
}