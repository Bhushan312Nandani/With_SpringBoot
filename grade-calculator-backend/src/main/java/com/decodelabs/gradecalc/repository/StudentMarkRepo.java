package com.decodelabs.gradecalc.repository;

import com.decodelabs.gradecalc.model.StudentMark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface StudentMarkRepo extends JpaRepository<StudentMark, UUID> {
}