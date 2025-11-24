package com.internshipmatchingai.backend.repositories;

import com.internshipmatchingai.backend.entities.MatchResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatchResultRepository extends JpaRepository<MatchResult, Long> {

    List<MatchResult> findByStudentId(Long studentId);

    List<MatchResult> findByInternshipId(Long internshipId);
}
