package tranquillity.workflowhr.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tranquillity.workflowhr.dto.ErrorDto;

import java.time.LocalDateTime;

@Slf4j
@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler({
            CandidateNotFoundException.class,
            InterviewNotFoundException.class
    })
    public ResponseEntity<ErrorDto> handleNotFoundException(RuntimeException e) {
        return buildErrorResponse(e, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CandidateDuplicatedException.class)
    public ResponseEntity<ErrorDto> handleDuplicatedException(CandidateDuplicatedException e) {
        return buildErrorResponse(e, HttpStatus.LOCKED);
    }

    @ExceptionHandler(InvalidStatusTransitionException.class)
    public ResponseEntity<ErrorDto> handleInvalidTransitionException(InvalidStatusTransitionException e) {
        return buildErrorResponse(e, HttpStatus.CONFLICT);
    }

    private ResponseEntity<ErrorDto> buildErrorResponse(RuntimeException e, HttpStatus status) {
        log.error("Error reponse", e);
        ErrorDto errorDto = new ErrorDto(
                e.getMessage(),
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase()
        );
        return new ResponseEntity<>(errorDto, status);
    }
}
