package tranquillity.workflowhr.dto.intrview;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Интервью Запрос DTO")
public class InterviewDtoRq {

    @NotNull(message = "Дата и время собеседования обязательны")
    @FutureOrPresent(message = "Дата собеседования не может быть в прошлом")
    @Schema(description = "Дата и время проведения собеседования", example = "2025-12-25T15:30:00")
    private LocalDateTime dateTime;

    @NotBlank(message = "ФИО собеседующих обязательно")
    @Schema(description = "ФИО собеседующих (через запятую)", example = "Петрова А.С., Сидоров В.К.")
    private String interviewers;

    @Schema(description = "Отзыв по итогам собеседования", example = "Кандидат показал хорошие знания Java Core", nullable = true)
    private String feedback;

    @NotNull(message = "ID кандидата обязателен")
    @Schema(description = "UUID кандидата", example = "Пример: 3a829534ff0eda731c0039ed1f5658394e6e58")
    private UUID candidateId;

}
