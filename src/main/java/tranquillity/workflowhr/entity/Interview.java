package tranquillity.workflowhr.entity;

import jakarta.persistence.*;
import lombok.*;
import tranquillity.workflowhr.enumiration.InterviewStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Interview {

    @Id
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private LocalDateTime dateTime;
    private String interviewers;
    private String feedBacks;

    @Enumerated(EnumType.STRING)
    private InterviewStatus interviewStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_id")
    private Candidate candidate;
}