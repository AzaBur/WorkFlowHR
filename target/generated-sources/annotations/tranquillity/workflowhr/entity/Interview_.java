package tranquillity.workflowhr.entity;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.LocalDateTime;
import java.util.UUID;
import tranquillity.workflowhr.enumiration.InterviewStatus;

@StaticMetamodel(Interview.class)
@Generated("org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
public abstract class Interview_ {

	
	/**
	 * @see tranquillity.workflowhr.entity.Interview#dateTime
	 **/
	public static volatile SingularAttribute<Interview, LocalDateTime> dateTime;
	
	/**
	 * @see tranquillity.workflowhr.entity.Interview#interviewStatus
	 **/
	public static volatile SingularAttribute<Interview, InterviewStatus> interviewStatus;
	
	/**
	 * @see tranquillity.workflowhr.entity.Interview#candidate
	 **/
	public static volatile SingularAttribute<Interview, Candidate> candidate;
	
	/**
	 * @see tranquillity.workflowhr.entity.Interview#interviewers
	 **/
	public static volatile SingularAttribute<Interview, String> interviewers;
	
	/**
	 * @see tranquillity.workflowhr.entity.Interview#feedBacks
	 **/
	public static volatile SingularAttribute<Interview, String> feedBacks;
	
	/**
	 * @see tranquillity.workflowhr.entity.Interview#id
	 **/
	public static volatile SingularAttribute<Interview, UUID> id;
	
	/**
	 * @see tranquillity.workflowhr.entity.Interview
	 **/
	public static volatile EntityType<Interview> class_;

	public static final String DATE_TIME = "dateTime";
	public static final String INTERVIEW_STATUS = "interviewStatus";
	public static final String CANDIDATE = "candidate";
	public static final String INTERVIEWERS = "interviewers";
	public static final String FEED_BACKS = "feedBacks";
	public static final String ID = "id";

}

