package com.internshipmatchingai.backend.repositories;

import com.internshipmatchingai.backend.entities.InternshipPosition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InternshipPositionRepository extends JpaRepository<InternshipPosition, Long> {

    List<InternshipPosition> findByCompanyId(Long companyId);
}
