package tranquillity.workflowhr.dto.statistics;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CandidateStatistics {
    private long totalCandidates;
    private long newCandidates;
    private long interviewCandidates;
    private long approvedCandidates;
    private long rejectedCandidates;

    private double newPercentage;
    private double interviewPercentage;
    private double approvedPercentage;
    private double rejectedPercentage;

    public CandidateStatistics calculateStatistics() {
        if(totalCandidates > 0) {
            this.newPercentage = (double) newCandidates / totalCandidates * 100;
            this.interviewPercentage = (double) interviewCandidates / totalCandidates * 100;
            this.approvedPercentage = (double) approvedCandidates / totalCandidates * 100;
            this.rejectedPercentage = (double) rejectedCandidates / totalCandidates * 100;
        }
        return this;
    }
}
