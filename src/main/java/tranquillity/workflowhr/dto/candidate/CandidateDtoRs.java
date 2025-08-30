package tranquillity.workflowhr.dto.candidate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tranquillity.workflowhr.enumiration.CandidateStatus;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Кандидат Ответ DTO")
public class CandidateDtoRs {

    @Schema(description = "ID кандидата", example = "Пример: 3a829534ff0eda731c0039ed1f5658394e6e58")
    private UUID id;

    @Schema(description = "ФИО кандидата", example = "Иванов Иван Иванович")
    private String fullName;

    @Schema(description = "Email адрес кандидата", example = "ivanov@gmail.com")
    private String email;

    @Schema(description = "Ссылка на резюме кандидата", example = "https://hh.ru/resume/UUID")
    private String resumeUrl;

    @Schema(description = "Статус кандидата", example = "NEW")
    private CandidateStatus candidateStatus;
}
