package tranquillity.workflowhr.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import tranquillity.workflowhr.dto.PageResponse;
import tranquillity.workflowhr.dto.candidate.CandidateDtoRq;
import tranquillity.workflowhr.dto.candidate.CandidateDtoRs;
import tranquillity.workflowhr.dto.statistics.CandidateStatistics;
import tranquillity.workflowhr.enumiration.CandidateStatus;

import jakarta.validation.Valid;
import java.util.UUID;

@Tag(name = "Candidates API", description = "API для управления кандидатами")
public interface CandidateApiDocs {

    @Operation(summary = "Создать нового кандидата", description = "Создает нового кандидата в системе")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Кандидат успешно создан",
                    content = @Content(schema = @Schema(implementation = CandidateDtoRs.class))),
            @ApiResponse(responseCode = "400", description = "Неверные входные данные"),
            @ApiResponse(responseCode = "409", description = "Кандидат с таким email или резюме уже существует")
    })
    ResponseEntity<CandidateDtoRs> createCandidate(@Valid @RequestBody CandidateDtoRq candidateDtoRq);


    @Operation(summary = "Найти кандидата по ID", description = "Возвращает кандидата по его идентификатору")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Кандидат найден",
                    content = @Content(schema = @Schema(implementation = CandidateDtoRs.class))),
            @ApiResponse(responseCode = "404", description = "Кандидат не найден")
    })
    ResponseEntity<CandidateDtoRs> findCandidateById(
            @Parameter(description = "UUID кандидата", example = "Введите ваш UUID. Пример: 3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id);


    @Operation(summary = "Найти кандидата по email", description = "Возвращает кандидата по email адресу")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Кандидат найден",
                    content = @Content(schema = @Schema(implementation = CandidateDtoRs.class))),
            @ApiResponse(responseCode = "404", description = "Кандидат не найден")
    })
    ResponseEntity<CandidateDtoRs> findCandidateByEmail(
            @Parameter(description = "Email адрес кандидата", example = "ivanov@gmail.com")
            @PathVariable String email);


    @Operation(summary = "Получить всех кандидатов", description = "Возвращает пагинированный список всех кандидатов")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список кандидатов получен",
                    content = @Content(schema = @Schema(implementation = PageResponse.class)))
    })
    ResponseEntity<PageResponse<CandidateDtoRs>> findAllCandidates(
            @Parameter(description = "Номер страницы (начинается с 0)", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Размер страницы", example = "10")
            @RequestParam(defaultValue = "10") int size,

            @Parameter(description = "Поле для сортировки в формате: field,asc|desc. Например: fullName,asc",
                    example = "fullName,asc")
            @RequestParam(required = false) String sort);


    @Operation(summary = "Обновить кандидата", description = "Обновляет информацию о кандидате")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Кандидат успешно обновлен",
                    content = @Content(schema = @Schema(implementation = CandidateDtoRs.class))),
            @ApiResponse(responseCode = "404", description = "Кандидат не найден"),
            @ApiResponse(responseCode = "409", description = "Конфликт данных (email или резюме уже существуют)")
    })
    ResponseEntity<CandidateDtoRs> updateCandidate(
            @Parameter(description = "UUID кандидата", example = "Введите ваш UUID. Пример: 3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id,
            @Valid @RequestBody CandidateDtoRq candidateDtoRq);


    @Operation(summary = "Обновить статус кандидата",
            description = "Обновляет статус кандидата с валидацией переходов между статусами")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Статус кандидата успешно обновлен",
                    content = @Content(schema = @Schema(implementation = CandidateDtoRs.class))),
            @ApiResponse(responseCode = "400", description = "Недопустимый переход статуса"),
            @ApiResponse(responseCode = "404", description = "Кандидат не найден")
    })
    ResponseEntity<CandidateDtoRs> updateCandidateStatus(
            @Parameter(description = "UUID кандидата", example = "Введите ваш UUID. Пример: 3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id,
            @Parameter(description = "Новый статус кандидата", example = "INTERVIEW",
                    schema = @Schema(implementation = CandidateStatus.class))
            @RequestParam CandidateStatus candidateStatus);


    @Operation(summary = "Удалить кандидата", description = "Удаляет кандидата из системы")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Кандидат успешно удален"),
            @ApiResponse(responseCode = "404", description = "Кандидат не найден")
    })
    ResponseEntity<Void> deleteCandidate(
            @Parameter(description = "UUID кандидата", example = "Введите ваш UUID. Пример: 3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id);


    @Operation(summary = "Получить статистику по кандидатам",
            description = "Возвращает статистику по кандидатам с группировкой по статусам")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Статистика получена",
                    content = @Content(schema = @Schema(implementation = CandidateStatistics.class)))
    })
    ResponseEntity<CandidateStatistics> getCandidateStatistics();
}