package tranquillity.workflowhr.entity;

import jakarta.persistence.*;
import lombok.*;
import tranquillity.workflowhr.enumiration.CandidateStatus;

import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Candidate {
    @Id
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String fullName;
    private String email;
    private String resumeUrl;

    @Enumerated(EnumType.STRING)
    private CandidateStatus candidateStatus;
}