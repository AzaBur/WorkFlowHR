package tranquillity.workflowhr.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tranquillity.workflowhr.api.CandidateApiDocs;
import tranquillity.workflowhr.dto.PageResponse;
import tranquillity.workflowhr.dto.candidate.CandidateDtoRq;
import tranquillity.workflowhr.dto.candidate.CandidateDtoRs;
import tranquillity.workflowhr.dto.statistics.CandidateStatistics;
import tranquillity.workflowhr.enumiration.CandidateStatus;
import tranquillity.workflowhr.service.CandidateService;

import java.util.UUID;

@RestController
@Slf4j
@RequestMapping("/api/v1/candidates")
@RequiredArgsConstructor
public class CandidateController implements CandidateApiDocs {

    private final CandidateService candidateService;

    @Override
    @PostMapping
    public ResponseEntity<CandidateDtoRs> createCandidate(@Validated @RequestBody CandidateDtoRq candidateDtoRq) {
        CandidateDtoRs response = candidateService.createCandidate(candidateDtoRq);
        log.info("Create Candidate response: {}", response);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    @GetMapping ("/id/{id}")
    public ResponseEntity<CandidateDtoRs> findCandidateById(@PathVariable UUID id) {
        CandidateDtoRs response = candidateService.findCandidateById(id);
        log.info("Find Candidate by ID response: {}", response);
        return ResponseEntity.ok(response);
    }

    @Override
    @GetMapping("/email/{email}")
    public ResponseEntity<CandidateDtoRs> findCandidateByEmail(@PathVariable String email) {
        CandidateDtoRs response = candidateService.findCandidateByEmail(email);
        log.info("Find Candidate by Email response: {}", response);
        return ResponseEntity.ok(response);
    }

    @Override
    @GetMapping
    public ResponseEntity<PageResponse<CandidateDtoRs>> findAllCandidates(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sort) {

        PageResponse<CandidateDtoRs> response = candidateService.findAllCandidates(page, size, sort);
        log.info("Find All Candidate response: {}", response);
        return ResponseEntity.ok(response);
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<CandidateDtoRs> updateCandidate(@PathVariable UUID id,
                                                          @RequestBody CandidateDtoRq candidateDtoRq) {
        CandidateDtoRs response =  candidateService.updateCandidate(id, candidateDtoRq);
        log.info("Update Candidate response: {}", response);
        return ResponseEntity.ok(response);
    }

    @Override
    @PatchMapping("/status/{id}")
    public ResponseEntity<CandidateDtoRs> updateCandidateStatus(@PathVariable UUID id,
                                                                @RequestParam CandidateStatus candidateStatus) {
        CandidateDtoRs response =  candidateService.updateCandidateStatus(id, candidateStatus);
        log.info("Update Candidate status response: {}", response);
        return ResponseEntity.ok(response);
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable UUID id) {
        candidateService.deleteCandidate(id);
        log.info("Delete Candidate response: {}", id);
        return ResponseEntity.noContent().build();
    }

    @Override
    @GetMapping("/getCandidateStatistics")
    public ResponseEntity<CandidateStatistics> getCandidateStatistics () {
        CandidateStatistics statistics = candidateService.getCandidateStatistics();
        log.info("Get candidate statistics");
        return ResponseEntity.ok(statistics);
    }
}
