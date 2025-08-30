package tranquillity.workflowhr.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tranquillity.workflowhr.api.InterviewApiDocs;
import tranquillity.workflowhr.dto.intrview.InterviewDtoRq;
import tranquillity.workflowhr.dto.intrview.InterviewDtoRs;
import tranquillity.workflowhr.enumiration.InterviewStatus;
import tranquillity.workflowhr.service.InterviewService;

import java.util.List;
import java.util.UUID;

@RestController
@Slf4j
@RequestMapping("/api/v1/interviews")
@RequiredArgsConstructor
public class InterviewController implements InterviewApiDocs {
    private final InterviewService interviewService;

    @Override
    @PostMapping
    public ResponseEntity<InterviewDtoRs> createInterview(@Validated @RequestBody InterviewDtoRq interviewDtoRq) {
        InterviewDtoRs response = interviewService.createInterview(interviewDtoRq);
        log.info("Create Interview response: {}", response);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    @GetMapping("/interviewer")
    public ResponseEntity<Page<InterviewDtoRs>> getByInterviewer(
            @RequestParam String interviewer,
            Pageable pageable
    ) {
        Page<InterviewDtoRs> response = interviewService.getByInterviewer(interviewer, pageable);
        log.info("Get Interviews by interviewer='{}' response: {}", interviewer, response.getContent());
        return ResponseEntity.ok(response);
    }

    @Override
    @GetMapping
    public ResponseEntity<Page<InterviewDtoRs>> getAllInterviews(Pageable pageable) {
        Page<InterviewDtoRs> response = interviewService.getAllInterviews(pageable);
        log.info("Get All Interviews (paginated) response: {} items", response.getTotalElements());
        return ResponseEntity.ok(response);
    }

    @Override
    @GetMapping("/all")
    public ResponseEntity<List<InterviewDtoRs>> getAllInterviewsList() {
        List<InterviewDtoRs> response = interviewService.getAllInterviews();
        log.info("Get All Interviews (list) response: {} items", response.size());
        return ResponseEntity.ok(response);
    }

    @Override
    @GetMapping("/candidate/{candidateId}")
    public ResponseEntity<Page<InterviewDtoRs>> getInterviewsByCandidateId(
            @PathVariable UUID candidateId, Pageable pageable) {
        Page<InterviewDtoRs> response = interviewService.getInterviewsByCandidateId(candidateId, pageable);
        log.info("Get Interviews by Candidate ID {} response: {} items", candidateId, response.getTotalElements());
        return ResponseEntity.ok(response);
    }

    @Override
    @GetMapping("/candidate/{candidateId}/all")
    public ResponseEntity<List<InterviewDtoRs>> getInterviewsByCandidateIdList(@PathVariable UUID candidateId) {
        List<InterviewDtoRs> response = interviewService.getInterviewsByCandidateId(candidateId);
        log.info("Get Interviews by Candidate ID {} (list) response: {} items", candidateId, response.size());
        return ResponseEntity.ok(response);
    }

    @Override
    @GetMapping("/result")
    public ResponseEntity<Page<InterviewDtoRs>> getInterviewsByResult(
            @RequestParam InterviewStatus result, Pageable pageable) {
        Page<InterviewDtoRs> response = interviewService.getInterviewsByResult(result, pageable);
        log.info("Get Interviews by Result {} response: {} items", result, response.getTotalElements());
        return ResponseEntity.ok(response);
    }

    @Override
    @GetMapping("/result/all")
    public ResponseEntity<List<InterviewDtoRs>> getInterviewsByResultList(@RequestParam InterviewStatus result) {
        List<InterviewDtoRs> response = interviewService.getInterviewByResult(result);
        log.info("Get Interviews by Result {} (list) response: {} items", result, response.size());
        return ResponseEntity.ok(response);
    }

    @Override
    @GetMapping("/upcoming")
    public ResponseEntity<Page<InterviewDtoRs>> getUpcomingInterviews(Pageable pageable) {
        Page<InterviewDtoRs> response = interviewService.getUpcomingInterviews(pageable);
        log.info("Get Upcoming Interviews response: {} items", response.getTotalElements());
        return ResponseEntity.ok(response);
    }

    @Override
    @GetMapping("/completed")
    public ResponseEntity<Page<InterviewDtoRs>> getCompletedInterviews(Pageable pageable) {
        Page<InterviewDtoRs> response = interviewService.getCompletedInterviews(pageable);
        log.info("Get Completed Interviews response: {} items", response.getTotalElements());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/asc")
    public ResponseEntity<Page<InterviewDtoRs>> getAllInterviewsOrderByDateTimeAsc(Pageable pageable) {
        Page<InterviewDtoRs> response = interviewService.getAllInterviewsOrderByDateTimeAsc(pageable);
        log.info("Get all interviews ordered ASC by dateTime: {}", response.getContent().size());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/desc")
    public ResponseEntity<Page<InterviewDtoRs>> getAllInterviewsOrderByDateTimeDesc(Pageable pageable) {
        Page<InterviewDtoRs> response = interviewService.getAllInterviewsOrderByDateTimeDesc(pageable);
        log.info("Get all interviews ordered DESC by dateTime: {}", response.getContent().size());
        return ResponseEntity.ok(response);
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<InterviewDtoRs> updateInterview(
            @PathVariable UUID id, @Validated @RequestBody InterviewDtoRq interviewDtoRq) {
        InterviewDtoRs response = interviewService.updateInterview(id, interviewDtoRq);
        log.info("Update Interview response: {}", response);
        return ResponseEntity.ok(response);
    }

    @Override
    @PatchMapping("/{id}/result")
    public ResponseEntity<InterviewDtoRs> updateInterviewResult(
            @PathVariable UUID id,
            @RequestParam InterviewStatus interviewStatus,
            @RequestParam(required = false) String feedback) {
        InterviewDtoRs response = interviewService.updateInterviewResult(id, interviewStatus, feedback);
        log.info("Update Interview Result response: {}", response);
        return ResponseEntity.ok(response);
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInterview(@PathVariable UUID id) {
        interviewService.deleteInterview(id);
        log.info("Delete Interview response: {}", id);
        return ResponseEntity.noContent().build();
    }
}