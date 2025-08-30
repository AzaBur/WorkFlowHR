package tranquillity.workflowhr.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import tranquillity.workflowhr.dto.intrview.InterviewDtoRq;
import tranquillity.workflowhr.dto.intrview.InterviewDtoRs;
import tranquillity.workflowhr.entity.Interview;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public abstract class InterviewMapper {

    public abstract InterviewDtoRs toResponse(Interview interview);

    public abstract Interview toEntity(InterviewDtoRq interviewDtoRq);

    public abstract void updateInterview(InterviewDtoRq interviewDtoRq, @MappingTarget Interview interview);
}
