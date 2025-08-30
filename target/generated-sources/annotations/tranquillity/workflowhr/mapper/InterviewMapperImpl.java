package tranquillity.workflowhr.mapper;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tranquillity.workflowhr.dto.intrview.InterviewDtoRq;
import tranquillity.workflowhr.dto.intrview.InterviewDtoRs;
import tranquillity.workflowhr.entity.Interview;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T22:11:51+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.2 (Amazon.com Inc.)"
)
@Component
public class InterviewMapperImpl extends InterviewMapper {

    @Override
    public InterviewDtoRs toResponse(Interview interview) {
        if ( interview == null ) {
            return null;
        }

        InterviewDtoRs.InterviewDtoRsBuilder interviewDtoRs = InterviewDtoRs.builder();

        interviewDtoRs.id( interview.getId() );
        interviewDtoRs.dateTime( interview.getDateTime() );
        interviewDtoRs.interviewers( interview.getInterviewers() );
        interviewDtoRs.interviewStatus( interview.getInterviewStatus() );

        return interviewDtoRs.build();
    }

    @Override
    public Interview toEntity(InterviewDtoRq interviewDtoRq) {
        if ( interviewDtoRq == null ) {
            return null;
        }

        Interview.InterviewBuilder interview = Interview.builder();

        interview.dateTime( interviewDtoRq.getDateTime() );
        interview.interviewers( interviewDtoRq.getInterviewers() );

        return interview.build();
    }

    @Override
    public void updateInterview(InterviewDtoRq interviewDtoRq, Interview interview) {
        if ( interviewDtoRq == null ) {
            return;
        }

        if ( interviewDtoRq.getDateTime() != null ) {
            interview.setDateTime( interviewDtoRq.getDateTime() );
        }
        if ( interviewDtoRq.getInterviewers() != null ) {
            interview.setInterviewers( interviewDtoRq.getInterviewers() );
        }
    }
}
