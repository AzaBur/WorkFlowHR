package tranquillity.workflowhr.enumiration;

import io.swagger.v3.oas.annotations.media.Schema;

public enum CandidateStatus {

    @Schema(description = "Новый кандидат")
    NEW,

    @Schema(description = "На интервью")
    INTERVIEW,

    @Schema(description = "Одобрен")
    APPROVED,

    @Schema(description = "Отклонен")
    REJECTED;

    public boolean isActive() {
        return this != APPROVED && this != REJECTED;
    }

    public boolean canTransitionTo(CandidateStatus nextCandidateStatus) {
        return switch (this) {
            case NEW -> nextCandidateStatus == INTERVIEW || nextCandidateStatus == REJECTED;
            case INTERVIEW -> nextCandidateStatus == APPROVED || nextCandidateStatus == REJECTED;
            case APPROVED, REJECTED -> false;
        };
    }

    public CandidateStatus getDefaultNextStatus() {
        return switch (this) {
            case NEW -> INTERVIEW;
            case INTERVIEW -> APPROVED;
            case APPROVED, REJECTED -> null;
        };
    }
}
