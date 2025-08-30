package tranquillity.workflowhr.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tranquillity.workflowhr.dto.PageResponse;
import tranquillity.workflowhr.dto.candidate.CandidateDtoRq;
import tranquillity.workflowhr.dto.candidate.CandidateDtoRs;
import tranquillity.workflowhr.dto.statistics.CandidateStatistics;
import tranquillity.workflowhr.entity.Candidate;
import tranquillity.workflowhr.enumiration.CandidateStatus;
import tranquillity.workflowhr.exception.CandidateDuplicatedException;
import tranquillity.workflowhr.exception.CandidateNotFoundException;
import tranquillity.workflowhr.exception.InvalidStatusTransitionException;
import tranquillity.workflowhr.mapper.CandidateMapper;
import tranquillity.workflowhr.repository.CandidateRepository;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static tranquillity.workflowhr.enumiration.CandidateStatus.*;

@Slf4j
@Service
@RequiredArgsConstructor
@CacheConfig(cacheNames = "candidates")
public class CandidateService {

    private final CandidateRepository candidateRepository;
    private final CandidateMapper candidateMapper;

    @Caching(evict = {
            @CacheEvict(value = "candidateStatistics", key = "'stats'"),
            @CacheEvict(value = "candidatesPage", allEntries = true)
    })
    @Transactional
    public CandidateDtoRs createCandidate(CandidateDtoRq candidateDtoRq) {
        validateCandidate(candidateDtoRq);

        Candidate candidate = candidateMapper.toEntity(candidateDtoRq);
        candidate.setCandidateStatus(NEW);

        Candidate saveCandidate = candidateRepository.save(candidate);
        log.info("Saved new candidate {}", saveCandidate.getId());
        return candidateMapper.toResponse(saveCandidate);
    }

    @Cacheable(key = "#id")
    @Transactional(readOnly = true)
    public CandidateDtoRs findCandidateById(UUID id) {
        log.info("Fetching candidate {} from DB", id);
        return candidateRepository.findById(id).map(candidateMapper::toResponse).orElseThrow(() -> {
            log.error("Cannot find candidate with id {}", id);
            return new CandidateNotFoundException("Cannot find candidate with id " + id);
        });
    }

    @Cacheable(value = "candidateEmail", key = "#email")
    @Transactional(readOnly = true)
    public CandidateDtoRs findCandidateByEmail(String email) {
        log.info("Fetching candidate by email {} from DB", email);
        return candidateRepository.findByEmail(email).map(candidateMapper::toResponse).orElseThrow(() -> {
            log.error("Cannot find candidate with email {}", email);
            return new CandidateNotFoundException("Cannot find candidate with email " + email);
        });
    }

    @Cacheable(value = "candidatesPage", key = "#page + '-' + #size + '-' + #sort")
    @Transactional(readOnly = true)
    public PageResponse<CandidateDtoRs> findAllCandidates(int page, int size, String sort) {
        Pageable pageable = createPageable(page, size, sort);
        log.info("Fetching candidates page {} from DB", page);
        Page<Candidate> candidatePage = candidateRepository.findAll(pageable);
        return buildPageResponse(candidatePage);
    }

    private Pageable createPageable(int page, int size, String sort) {
        if (sort != null && !sort.trim().isEmpty()) {
            try {
                String[] sortParams = sort.split(",");
                if (sortParams.length == 2) {
                    String field = sortParams[0].trim();
                    Sort.Direction direction = Sort.Direction.fromString(sortParams[1].trim());

                    if (!isValidSortField(field)) {
                        log.warn("Invalid sort field: {}. Using default sorting", field);
                        return PageRequest.of(page, size);
                    }

                    return PageRequest.of(page, size, Sort.by(direction, field));
                }
            } catch (IllegalArgumentException e) {
                log.warn("Invalid sort parameter: {}. Using default sorting", sort);
            }
        }
        return PageRequest.of(page, size);
    }

    private boolean isValidSortField(String field) {
        return Arrays.asList("id", "fullName", "email", "resumeUrl", "candidateStatus").contains(field);
    }

    @Caching(evict = {
            @CacheEvict(key = "#id"),
            @CacheEvict(value = "candidateStatistics", key = "'stats'"),
            @CacheEvict(value = "candidatesPage", allEntries = true)
    })
    @Transactional
    public CandidateDtoRs updateCandidate(UUID id, CandidateDtoRq candidateDtoRq) {
        Candidate existingCandidate = candidateRepository.findById(id).orElseThrow(() -> {
            log.error("When updating cannot find candidate with id {}", id);
            return new CandidateNotFoundException("Cannot find candidate with id " + id);
        });

        validateCandidateForUpdate(existingCandidate, candidateDtoRq);
        candidateMapper.updateCandidate(candidateDtoRq, existingCandidate);

        Candidate updatedCandidate = candidateRepository.save(existingCandidate);
        log.info("Updated existing candidate {}", updatedCandidate.getId());
        return candidateMapper.toResponse(updatedCandidate);
    }

    @Caching(evict = {
            @CacheEvict(key = "#id"),
            @CacheEvict(value = "candidateStatistics", key = "'stats'"),
            @CacheEvict(value = "candidatesPage", allEntries = true)
    })
    @Transactional
    public CandidateDtoRs updateCandidateStatus(UUID id, CandidateStatus newCandidateStatus) {
        Candidate candidate = candidateRepository.findById(id).orElseThrow(() -> {
            log.error("When updating status cannot find candidate with id {}", id);
            return new CandidateNotFoundException("Cannot find candidate with id " + id);
        });
        CandidateStatus currentCandidateStatus = candidate.getCandidateStatus();

        validateStatusTransition(currentCandidateStatus, newCandidateStatus);
        candidate.setCandidateStatus(newCandidateStatus);

        Candidate saveCandidate = candidateRepository.save(candidate);
        log.info("Candidate {} status changed from {} to {}", id, currentCandidateStatus, newCandidateStatus);
        return candidateMapper.toResponse(saveCandidate);
    }

    @Caching(evict = {
            @CacheEvict(key = "#id"),
            @CacheEvict(value = "candidateStatistics", key = "'stats'"),
            @CacheEvict(value = "candidatesPage", allEntries = true)
    })
    @Transactional
    public void deleteCandidate(UUID id) {
        if(!candidateRepository.existsById(id)) {
            log.error("When deleting cannot find candidate with id {}", id);
            throw new CandidateNotFoundException("Cannot find candidate with id " + id);
        }
        candidateRepository.deleteById(id);
        log.info("Candidate with id {} deleted", id);
    }

    @Cacheable(value = "candidateStatics", key = "'stats'")
    @Transactional(readOnly = true)
    public CandidateStatistics getCandidateStatistics() {
        log.info("Calculating candidate statistics(not from cache)");
        return CandidateStatistics.builder()
                .totalCandidates(candidateRepository.count())
                .newCandidates(candidateRepository.countByCandidateStatus(NEW))
                .interviewCandidates(candidateRepository.countByCandidateStatus(INTERVIEW))
                .approvedCandidates(candidateRepository.countByCandidateStatus(APPROVED))
                .rejectedCandidates(candidateRepository.countByCandidateStatus(REJECTED))
                .build()
                .calculateStatistics();
    }

    private void validateCandidate(CandidateDtoRq candidateDtoRq) {
        if (candidateRepository.findByEmail(candidateDtoRq.getEmail()).isPresent()) {
            log.warn("Email: {} already exists", candidateDtoRq.getEmail());
            throw new CandidateDuplicatedException("Email is already in use");
        }
        if (candidateRepository.findByResumeUrl(candidateDtoRq.getResumeUrl()).isPresent()) {
            log.warn("Resume Url: {} already exists", candidateDtoRq.getResumeUrl());
            throw new CandidateDuplicatedException("Resume Url is already in use");
        }
    }

    private void validateCandidateForUpdate(Candidate existingCandidate, CandidateDtoRq candidateDtoRq) {
        if(!existingCandidate.getEmail().equals(candidateDtoRq.getEmail()) &&
                candidateRepository.findByEmail(candidateDtoRq.getEmail()).isPresent()) {
            log.warn("Email for update: {} already exists", candidateDtoRq.getEmail());
            throw new CandidateDuplicatedException("Email is already in use");
        }
        if(!existingCandidate.getResumeUrl().equals(candidateDtoRq.getResumeUrl()) &&
                candidateRepository.findByResumeUrl(candidateDtoRq.getResumeUrl()).isPresent()) {
            log.warn("Resume Url for update: {} already exists", candidateDtoRq.getResumeUrl());
            throw new CandidateDuplicatedException("Resume Url is already in use");
        }
    }

    private PageResponse<CandidateDtoRs> buildPageResponse (Page<Candidate> candidatePage) {
        List<CandidateDtoRs> content = candidatePage.getContent().stream()
                .map(candidateMapper::toResponse)
                .collect(Collectors.toList());

        return PageResponse.<CandidateDtoRs>builder()
                .content(content)
                .currentPage(candidatePage.getNumber())
                .totalPages(candidatePage.getTotalPages())
                .totalElements(candidatePage.getTotalElements())
                .pageSize(candidatePage.getSize())
                .first(candidatePage.isFirst())
                .last(candidatePage.isLast())
                .build();
    }

    private void validateStatusTransition(CandidateStatus currentCandidateStatus, CandidateStatus newCandidateStatus) {
        if (!currentCandidateStatus.canTransitionTo(newCandidateStatus)) {
            log.warn("Cannot transition status candidate {} to {}", currentCandidateStatus, newCandidateStatus);
            throw new InvalidStatusTransitionException(
                    String.format("Cannot transition status candidate %s to %s", currentCandidateStatus, newCandidateStatus)
            );
        }
    }
}
