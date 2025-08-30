package tranquillity.workflowhr.enumiration;

import io.swagger.v3.oas.annotations.media.Schema;

public enum InterviewStatus {
    @Schema(description = "Прошел")
    PASSED,
    @Schema(description = "Провалил")
    FAILED,
    @Schema(description = "В ожидании")
    PENDING,
    @Schema(description = "Нужно дополнительное интервью")
    NEEDS_ADDITIONAL_INTERVIEW
}
