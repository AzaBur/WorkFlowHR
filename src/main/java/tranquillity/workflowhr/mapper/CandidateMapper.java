package tranquillity.workflowhr.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import tranquillity.workflowhr.dto.candidate.CandidateDtoRq;
import tranquillity.workflowhr.dto.candidate.CandidateDtoRs;
import tranquillity.workflowhr.entity.Candidate;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public abstract class CandidateMapper {

    public abstract CandidateDtoRs toResponse(Candidate candidate);

    public abstract Candidate toEntity(CandidateDtoRq candidateDtoRq);

    public abstract void updateCandidate(CandidateDtoRq candidateDtoRq, @MappingTarget Candidate candidate);
}
