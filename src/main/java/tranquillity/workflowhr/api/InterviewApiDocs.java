package tranquillity.workflowhr.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import tranquillity.workflowhr.dto.intrview.InterviewDtoRq;
import tranquillity.workflowhr.dto.intrview.InterviewDtoRs;
import tranquillity.workflowhr.enumiration.InterviewStatus;

import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;

@Tag(name = "Interviews API", description = "API для управления собеседованиями")
public interface InterviewApiDocs {

    @Operation(summary = "Создать новое собеседование", description = "Создает новое собеседование для кандидата")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Собеседование успешно создано",
                    content = @Content(schema = @Schema(implementation = InterviewDtoRs.class))),
            @ApiResponse(responseCode = "400", description = "Неверные входные данные"),
            @ApiResponse(responseCode = "404", description = "Кандидат не найден"),
            @ApiResponse(responseCode = "409", description = "Недопустимый статус кандидата для создания собеседования")
    })
    ResponseEntity<InterviewDtoRs> createInterview(@Valid @RequestBody InterviewDtoRq interviewDtoRq);


    @Operation(
            summary = "Получить список собеседований по имени интервьюера",
            description = "Возвращает страницу собеседований, отфильтрованных по имени интервьюера (поиск без учета регистра). " +
                    "Поддерживает параметры пагинации page, size, sort."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список собеседований найден",
                    content = @Content(schema = @Schema(implementation = InterviewDtoRs.class))),
            @ApiResponse(responseCode = "404", description = "Собеседования не найдены")
    })
    ResponseEntity<Page<InterviewDtoRs>> getByInterviewer(
            @Parameter(description = "Имя интервьюера (поиск без учета регистра)", example = "Ivanov")
            @RequestParam String interviewer,
            @Parameter(hidden = true) Pageable pageable
    );


    @Operation(summary = "Получить все собеседования", description = "Возвращает пагинированный список всех собеседований")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список собеседований получен",
                    content = @Content(schema = @Schema(implementation = Page.class)))
    })
    ResponseEntity<Page<InterviewDtoRs>> getAllInterviews(
            @Parameter(description = "Параметры пагинации и сортировки. Пример: ?page=0&size=10&sort=dateTime,desc")
            Pageable pageable);


    @Operation(summary = "Получить все собеседования (без пагинации)",
            description = "Возвращает полный список всех собеседований")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список собеседований получен",
                    content = @Content(schema = @Schema(implementation = InterviewDtoRs.class)))
    })
    ResponseEntity<List<InterviewDtoRs>> getAllInterviewsList();


    @Operation(summary = "Получить собеседования кандидата",
            description = "Возвращает пагинированный список собеседований конкретного кандидата")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список собеседований кандидата получен",
                    content = @Content(schema = @Schema(implementation = Page.class))),
            @ApiResponse(responseCode = "404", description = "Кандидат не найден")
    })
    ResponseEntity<Page<InterviewDtoRs>> getInterviewsByCandidateId(
            @Parameter(description = "UUID кандидата", example = "Введите ваш UUID. Пример: 3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID candidateId,
            @Parameter(description = "Параметры пагинации и сортировки") Pageable pageable);


    @Operation(summary = "Получить собеседования кандидата (без пагинации)",
            description = "Возвращает полный список собеседований конкретного кандидата")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список собеседований кандидата получен",
                    content = @Content(schema = @Schema(implementation = InterviewDtoRs.class))),
            @ApiResponse(responseCode = "404", description = "Кандидат не найден")
    })
    ResponseEntity<List<InterviewDtoRs>> getInterviewsByCandidateIdList(
            @Parameter(description = "UUID кандидата", example = "Введите ваш UUID. Пример: 3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID candidateId);


    @Operation(summary = "Получить собеседования по результату",
            description = "Возвращает пагинированный список собеседований с определенным результатом")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список собеседований по результату получен",
                    content = @Content(schema = @Schema(implementation = Page.class)))
    })
    ResponseEntity<Page<InterviewDtoRs>> getInterviewsByResult(
            @Parameter(description = "Результат собеседования", example = "PASSED",
                    schema = @Schema(implementation = InterviewStatus.class))
            @RequestParam InterviewStatus result,
            @Parameter(description = "Параметры пагинации и сортировки") Pageable pageable);


    @Operation(summary = "Получить собеседования по результату (без пагинации)",
            description = "Возвращает полный список собеседований с определенным результатом")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список собеседований по результату получен",
                    content = @Content(schema = @Schema(implementation = InterviewDtoRs.class)))
    })
    ResponseEntity<List<InterviewDtoRs>> getInterviewsByResultList(
            @Parameter(description = "Результат собеседования", example = "PASSED",
                    schema = @Schema(implementation = InterviewStatus.class))
            @RequestParam InterviewStatus result);


    @Operation(summary = "Получить предстоящие собеседования",
            description = "Возвращает paginated список предстоящих собеседований")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список предстоящих собеседований получен",
                    content = @Content(schema = @Schema(implementation = Page.class)))
    })
    ResponseEntity<Page<InterviewDtoRs>> getUpcomingInterviews(
            @Parameter(description = "Параметры пагинации и сортировки") Pageable pageable);


    @Operation(summary = "Получить завершенные собеседования",
            description = "Возвращает пагинированный список завершенных собеседований")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список завершенных собеседований получен",
                    content = @Content(schema = @Schema(implementation = Page.class)))
    })
    ResponseEntity<Page<InterviewDtoRs>> getCompletedInterviews(
            @Parameter(description = "Параметры пагинации и сортировки") Pageable pageable);


    @Operation(
            summary = "Получить все собеседования по возрастанию даты",
            description = "Возвращает страницу собеседований, отсортированных по дате и времени в порядке возрастания. " +
                    "Поддерживает параметры пагинации: page, size, sort."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список собеседований найден",
                    content = @Content(schema = @Schema(implementation = InterviewDtoRs.class)))
    })
    ResponseEntity<Page<InterviewDtoRs>> getAllInterviewsOrderByDateTimeAsc(
            @Parameter(hidden = true) Pageable pageable
    );


    @Operation(
            summary = "Получить все собеседования по убыванию даты",
            description = "Возвращает страницу собеседований, отсортированных по дате и времени в порядке убывания. " +
                    "Поддерживает параметры пагинации: page, size, sort."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список собеседований найден",
                    content = @Content(schema = @Schema(implementation = InterviewDtoRs.class)))
    })
    ResponseEntity<Page<InterviewDtoRs>> getAllInterviewsOrderByDateTimeDesc(
            @Parameter(hidden = true) Pageable pageable
    );


    @Operation(summary = "Обновить собеседование", description = "Обновляет информацию о собеседовании")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Собеседование успешно обновлено",
                    content = @Content(schema = @Schema(implementation = InterviewDtoRs.class))),
            @ApiResponse(responseCode = "404", description = "Собеседование не найдено")
    })
    ResponseEntity<InterviewDtoRs> updateInterview(
            @Parameter(description = "UUID собеседования", example = "Введите ваш UUID. Пример: 3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id,
            @Valid @RequestBody InterviewDtoRq interviewDtoRq);


    @Operation(summary = "Обновить результат собеседования",
            description = "Обновляет результат собеседования и статус кандидата")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Результат собеседования успешно обновлен",
                    content = @Content(schema = @Schema(implementation = InterviewDtoRs.class))),
            @ApiResponse(responseCode = "404", description = "Собеседование не найдено")
    })
    ResponseEntity<InterviewDtoRs> updateInterviewResult(
            @Parameter(description = "UUID собеседования", example = "Введите ваш UUID. Пример: 3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id,
            @Parameter(description = "Результат собеседования", example = "PASSED",
                    schema = @Schema(implementation = InterviewStatus.class))
            @RequestParam InterviewStatus interviewStatus,
            @Parameter(description = "Отзыв по собеседованию", example = "Кандидат показал хорошие знания")
            @RequestParam(required = false) String feedback);


    @Operation(summary = "Удалить собеседование", description = "Удаляет собеседование из системы")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Собеседование успешно удалено"),
            @ApiResponse(responseCode = "404", description = "Собеседование не найдено")
    })
    ResponseEntity<Void> deleteInterview(
            @Parameter(description = "UUID собеседования", example = "Введите ваш UUID. Пример: 3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id);
}