package tranquillity.workflowhr.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import tranquillity.workflowhr.entity.Candidate;
import tranquillity.workflowhr.enumiration.CandidateStatus;

import java.util.Optional;
import java.util.UUID;

public interface CandidateRepository extends JpaRepository<Candidate, UUID> {

    Optional<Candidate> findByEmail(String email);
    Optional<Candidate> findByResumeUrl(String resumeUrl);

    Page<Candidate> findAll(Pageable pageable);

    long countByCandidateStatus(CandidateStatus candidateStatus);
}
