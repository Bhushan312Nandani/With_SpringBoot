package com.decodelabs.gradecalc.service;

import com.decodelabs.gradecalc.model.Student;
import com.decodelabs.gradecalc.model.StudentMark;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GradeCalcService {

    // The deterministic processing core
    public AcademicReport generateReport(Student student) {
        List<StudentMark> marksList = student.getMarks();
        
        if (marksList == null || marksList.isEmpty()) {
            return new AcademicReport(0, 0.0, "F");
        }

        int totalMarks = 0;
        int subjectCount = marksList.size();

        // 1. Process: Accumulation (The Loop)
        for (StudentMark mark : marksList) {
            totalMarks += mark.getMarksObtained();
        }

        // 2. Process: Calculation (Preventing Java Integer Truncation Trap)
        double averagePercentage = (double) totalMarks / subjectCount;

        // 3. Process: Classification (The Logic Ladder)
        String grade = assignGrade(averagePercentage);

        return new AcademicReport(totalMarks, averagePercentage, grade);
    }

    // The rigid Rules Engine ladder
    private String assignGrade(double averagePercentage) {
        if (averagePercentage >= 90) return "A";
        if (averagePercentage >= 80) return "B";
        if (averagePercentage >= 70) return "C";
        if (averagePercentage >= 60) return "D";
        return "F";
    }

    // A lightweight Record (DTO) to bundle the results together for the API
    public record AcademicReport(int totalMarks, double averagePercentage, String grade) {}
}