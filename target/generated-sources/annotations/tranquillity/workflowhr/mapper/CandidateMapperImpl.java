package tranquillity.workflowhr.mapper;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tranquillity.workflowhr.dto.candidate.CandidateDtoRq;
import tranquillity.workflowhr.dto.candidate.CandidateDtoRs;
import tranquillity.workflowhr.entity.Candidate;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-28T22:11:51+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.2 (Amazon.com Inc.)"
)
@Component
public class CandidateMapperImpl extends CandidateMapper {

    @Override
    public CandidateDtoRs toResponse(Candidate candidate) {
        if ( candidate == null ) {
            return null;
        }

        CandidateDtoRs.CandidateDtoRsBuilder candidateDtoRs = CandidateDtoRs.builder();

        candidateDtoRs.id( candidate.getId() );
        candidateDtoRs.fullName( candidate.getFullName() );
        candidateDtoRs.email( candidate.getEmail() );
        candidateDtoRs.resumeUrl( candidate.getResumeUrl() );
        candidateDtoRs.candidateStatus( candidate.getCandidateStatus() );

        return candidateDtoRs.build();
    }

    @Override
    public Candidate toEntity(CandidateDtoRq candidateDtoRq) {
        if ( candidateDtoRq == null ) {
            return null;
        }

        Candidate.CandidateBuilder candidate = Candidate.builder();

        candidate.fullName( candidateDtoRq.getFullName() );
        candidate.email( candidateDtoRq.getEmail() );
        candidate.resumeUrl( candidateDtoRq.getResumeUrl() );

        return candidate.build();
    }

    @Override
    public void updateCandidate(CandidateDtoRq candidateDtoRq, Candidate candidate) {
        if ( candidateDtoRq == null ) {
            return;
        }

        if ( candidateDtoRq.getFullName() != null ) {
            candidate.setFullName( candidateDtoRq.getFullName() );
        }
        if ( candidateDtoRq.getEmail() != null ) {
            candidate.setEmail( candidateDtoRq.getEmail() );
        }
        if ( candidateDtoRq.getResumeUrl() != null ) {
            candidate.setResumeUrl( candidateDtoRq.getResumeUrl() );
        }
    }
}
