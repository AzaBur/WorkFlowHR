package tranquillity.workflowhr.dto.intrview;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tranquillity.workflowhr.enumiration.InterviewStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Ответ с данными собеседования")
public class InterviewDtoRs {
    @Schema(description = "UUID собеседования", example = "Пример: 3a829534ff0eda731c0039ed1f5658394e6e58")
    private UUID id;

    @Schema(description = "Дата и время проведения собеседования", example = "2025-12-25T15:30:00")
    private LocalDateTime dateTime;

    @Schema(description = "ФИО собеседующих (через запятую)", example = "Петрова А.С., Сидоров В.К.")
    private String interviewers;

    @Schema(description = "Отзыв по итогам собеседования", example = "Кандидат показал хорошие знания Java Core")
    private String feedback;

    @Schema(description = "Результат собеседования", example = "PASSED")
    private InterviewStatus interviewStatus;

    @Schema(description = "Данные кандидата")
    private UUID candidateId;
}
