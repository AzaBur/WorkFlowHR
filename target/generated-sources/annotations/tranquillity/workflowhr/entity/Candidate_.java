package tranquillity.workflowhr.entity;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.util.UUID;
import tranquillity.workflowhr.enumiration.CandidateStatus;

@StaticMetamodel(Candidate.class)
@Generated("org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
public abstract class Candidate_ {

	
	/**
	 * @see tranquillity.workflowhr.entity.Candidate#resumeUrl
	 **/
	public static volatile SingularAttribute<Candidate, String> resumeUrl;
	
	/**
	 * @see tranquillity.workflowhr.entity.Candidate#candidateStatus
	 **/
	public static volatile SingularAttribute<Candidate, CandidateStatus> candidateStatus;
	
	/**
	 * @see tranquillity.workflowhr.entity.Candidate#fullName
	 **/
	public static volatile SingularAttribute<Candidate, String> fullName;
	
	/**
	 * @see tranquillity.workflowhr.entity.Candidate#id
	 **/
	public static volatile SingularAttribute<Candidate, UUID> id;
	
	/**
	 * @see tranquillity.workflowhr.entity.Candidate
	 **/
	public static volatile EntityType<Candidate> class_;
	
	/**
	 * @see tranquillity.workflowhr.entity.Candidate#email
	 **/
	public static volatile SingularAttribute<Candidate, String> email;

	public static final String RESUME_URL = "resumeUrl";
	public static final String CANDIDATE_STATUS = "candidateStatus";
	public static final String FULL_NAME = "fullName";
	public static final String ID = "id";
	public static final String EMAIL = "email";

}

