package tranquillity.workflowhr.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorDto {
    private String error;
    private LocalDateTime timestamp;
    private int statusCode;
    private String statusName;
}
