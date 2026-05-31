package com.decodelabs.gradecalc.controller;

import com.decodelabs.gradecalc.model.Student;
import com.decodelabs.gradecalc.model.StudentMark;
import com.decodelabs.gradecalc.service.GradeCalcService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class GradeController {

    private final GradeCalcService gradeService;

    // Dependency Injection: Spring automatically provides the Service here
    public GradeController(GradeCalcService gradeService) {
        this.gradeService = gradeService;
    }

    // This annotation maps directly to "calculateGrades" in your schema.graphqls
    @QueryMapping
    public GradeCalcService.AcademicReport calculateGrades(@Argument List<MarkInput> marks) {
        
        // 1. Create a temporary student to hold the incoming web data
        Student tempStudent = new Student("Web User");
        
        // 2. Map the incoming GraphQL data to our Database Entities
        for (MarkInput input : marks) {
            tempStudent.addMark(new StudentMark(input.subjectName(), input.marksObtained()));
        }

        // 3. Let the Phase 2 Rules Engine do the heavy lifting!
        return gradeService.generateReport(tempStudent);
    }
    
    // A lightweight Data Transfer Object (DTO) for the incoming GraphQL arguments
    public record MarkInput(String subjectName, int marksObtained) {}
}