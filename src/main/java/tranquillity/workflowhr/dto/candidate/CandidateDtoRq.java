package tranquillity.workflowhr.dto.candidate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Кандидат Запрос DTO")
public class CandidateDtoRq {

    @NotBlank(message = "ФИО не должно быть пустым")
    @Schema(description = "ФИО кандидата", example = "Иванов Иван Иванович")
    private String fullName;

    @Email(message = "Email должен быть валидным: ivanov@gmail.com")
    @Schema(description = "Email адрес кандидата", example = "ivanov@gmail.com")
    private String email;

    @NotBlank(message = "Ссылка на резюме кандидата обязательна")
    @URL(message = "Ссылка на резюме должна быть валидным URL")
    @Schema(description = "Ссылка на резюме кандидата", example = "https://kazan.hh.ru/resume/UUID")
    private String resumeUrl;
}
