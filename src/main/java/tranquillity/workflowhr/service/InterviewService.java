package tranquillity.workflowhr.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tranquillity.workflowhr.dto.intrview.InterviewDtoRq;
import tranquillity.workflowhr.dto.intrview.InterviewDtoRs;
import tranquillity.workflowhr.entity.Candidate;
import tranquillity.workflowhr.entity.Interview;
import tranquillity.workflowhr.enumiration.InterviewStatus;
import tranquillity.workflowhr.enumiration.CandidateStatus;
import tranquillity.workflowhr.exception.CandidateNotFoundException;
import tranquillity.workflowhr.exception.InterviewNotFoundException;
import tranquillity.workflowhr.exception.InvalidStatusTransitionException;
import tranquillity.workflowhr.mapper.InterviewMapper;
import tranquillity.workflowhr.repository.CandidateRepository;
import tranquillity.workflowhr.repository.InterviewRepository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InterviewService  {

    private final InterviewRepository interviewRepository;
    private final CandidateRepository candidateRepository;
    private final InterviewMapper interviewMapper;

    @Transactional
    public InterviewDtoRs createInterview(InterviewDtoRq interviewDtoRq) {
        Candidate candidate = candidateRepository.findById(interviewDtoRq.getCandidateId()).orElseThrow(() ->
                new CandidateNotFoundException("Cannot found candidate with ID {}" + interviewDtoRq.getCandidateId()));
        if(candidate.getCandidateStatus() != CandidateStatus.NEW &&
                candidate.getCandidateStatus() != CandidateStatus.INTERVIEW) {
            throw new InvalidStatusTransitionException("Cannot create interview with this status: {}" + candidate.getCandidateStatus());
        }
        candidate.setCandidateStatus(CandidateStatus.INTERVIEW);
        candidateRepository.save(candidate);

        Interview interview = interviewMapper.toEntity(interviewDtoRq);
        interview.setCandidate(candidate);
        interview.setInterviewStatus(InterviewStatus.PENDING);

        Interview savedInterview = interviewRepository.save(interview);
        log.info("Interview created: " + savedInterview);
        return interviewMapper.toResponse(savedInterview);
    }

    public Page<InterviewDtoRs> getAllInterviews(Pageable pageable) {
        return interviewRepository.findAll(pageable)
                .map(interviewMapper::toResponse);
    }

    public Page<InterviewDtoRs> getInterviewsByCandidateId(UUID candidateId, Pageable pageable) {
        return interviewRepository.findByCandidateId(candidateId, pageable)
                .map(interviewMapper::toResponse);
    }

    public Page<InterviewDtoRs> getInterviewsByResult(InterviewStatus result, Pageable pageable) {
        return interviewRepository.findByInterviewStatus(result, pageable)
                .map(interviewMapper::toResponse);
    }

    public Page<InterviewDtoRs> getUpcomingInterviews(Pageable pageable) {
        return interviewRepository.findUpcomingInterviews(pageable)
                .map(interviewMapper::toResponse);
    }

    public Page<InterviewDtoRs> getCompletedInterviews(Pageable pageable) {
        return interviewRepository.findCompletedInterviews(pageable)
                .map(interviewMapper::toResponse);
    }

    public Page<InterviewDtoRs> getAllInterviewsOrderByDateTimeAsc(Pageable pageable) {
        return interviewRepository.findAllByOrderByDateTimeAsc(pageable)
                .map(interviewMapper::toResponse);
    }

    public Page<InterviewDtoRs> getAllInterviewsOrderByDateTimeDesc(Pageable pageable) {
        return interviewRepository.findAllByOrderByDateTimeDesc(pageable)
                .map(interviewMapper::toResponse);
    }

    public Page<InterviewDtoRs> getByInterviewer(String interviewer, Pageable pageable) {
        return interviewRepository.findByInterviewerContainingIgnoreCase(interviewer, pageable)
                .map(interviewMapper::toResponse);
    }

    public List<InterviewDtoRs> getInterviewsByCandidateId(UUID candidateId) {
        return interviewRepository.findByCandidateId(candidateId).stream()
                .map(interviewMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<InterviewDtoRs> getInterviewByResult(InterviewStatus interviewStatus) {
        return interviewRepository.findByInterviewStatus(interviewStatus).stream()
                .map(interviewMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<InterviewDtoRs> getAllInterviews() {
        return interviewRepository.findAll().stream()
                .map(interviewMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public InterviewDtoRs updateInterview(UUID id, InterviewDtoRq interviewDtoRq) {
        Interview interview = interviewRepository.findById(id).orElseThrow(() -> {
            log.error("When updating cannot find interview with id {}", id);
            return new InterviewNotFoundException("Cannot find interview with id " + id);
        });

        interviewMapper.updateInterview(interviewDtoRq, interview);

        Interview updatedInterview = interviewRepository.save(interview);
        log.info("Interview updated: " + updatedInterview);
        return interviewMapper.toResponse(updatedInterview);
    }

    @Transactional
    public InterviewDtoRs updateInterviewResult (UUID id, InterviewStatus interviewStatus, String feedback) {
        Interview interview = interviewRepository.findById(id).orElseThrow(() -> {
            log.error("When updating interview result cannot find interview with id {}", id);
            return new InterviewNotFoundException("Cannot find interview with id " + id);
        });

        interview.setInterviewStatus(interviewStatus);
        if(feedback != null) {
            interview.setFeedBacks(feedback);
        }

        Candidate candidate = interview.getCandidate();
        if(interviewStatus == InterviewStatus.PASSED) {
            candidate.setCandidateStatus(CandidateStatus.APPROVED);
        }
        if (interviewStatus == InterviewStatus.FAILED) {
            candidate.setCandidateStatus(CandidateStatus.REJECTED);
        }
        candidateRepository.save(candidate);

        Interview updatedInterview = interviewRepository.save(interview);
        return interviewMapper.toResponse(updatedInterview);
    }

    @Transactional
    public void deleteInterview(UUID id) {
        if(!interviewRepository.existsById(id)) {
            throw new InterviewNotFoundException("When deleting interview cannot find interview with id " + id);
        }
        interviewRepository.deleteById(id);
    }
}
