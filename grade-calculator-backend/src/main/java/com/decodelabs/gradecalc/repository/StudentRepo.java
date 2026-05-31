package com.decodelabs.gradecalc.repository;

import com.decodelabs.gradecalc.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface StudentRepo extends JpaRepository<Student, UUID> {
    // Spring Boot writes the SQL for this automatically!
}