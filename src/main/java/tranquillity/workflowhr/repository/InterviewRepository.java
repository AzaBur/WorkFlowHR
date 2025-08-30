package tranquillity.workflowhr.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tranquillity.workflowhr.entity.Interview;
import tranquillity.workflowhr.enumiration.InterviewStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface InterviewRepository extends JpaRepository<Interview, UUID> {

    List<Interview> findByCandidateId(UUID candidateId);
    List<Interview> findByInterviewStatus(InterviewStatus result);

    Page<Interview> findByCandidateId(UUID candidateId, Pageable pageable);
    Page<Interview> findByInterviewStatus(InterviewStatus result, Pageable pageable);

    @Query("SELECT i FROM Interview i WHERE i.dateTime > :currentTime ORDER BY i.dateTime ASC")
    Page<Interview> findUpcomingInterviews(@Param("currentTime") LocalDateTime currentTime, Pageable pageable);

    @Query("SELECT i FROM Interview i WHERE i.dateTime <= :currentTime ORDER BY i.dateTime DESC")
    Page<Interview> findCompletedInterviews(@Param("currentTime") LocalDateTime currentTime, Pageable pageable);

    default Page<Interview> findUpcomingInterviews(Pageable pageable) {
        return findUpcomingInterviews(LocalDateTime.now(), pageable);
    }

    default Page<Interview> findCompletedInterviews(Pageable pageable) {
        return findCompletedInterviews(LocalDateTime.now(), pageable);
    }

    Page<Interview> findAllByOrderByDateTimeAsc(Pageable pageable);
    Page<Interview> findAllByOrderByDateTimeDesc(Pageable pageable);

    @Query("SELECT i FROM Interview i WHERE LOWER(i.interviewers) LIKE LOWER(CONCAT('%', :interviewer, '%'))")
    Page<Interview> findByInterviewerContainingIgnoreCase(@Param("interviewer") String interviewer, Pageable pageable);
}