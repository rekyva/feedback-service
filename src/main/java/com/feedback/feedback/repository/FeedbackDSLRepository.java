package com.feedback.feedback.repository;

import com.feedback.feedback.entity.Feedback;
import com.feedback.feedback.entity.QFeedback;
import com.feedback.feedback.enums.ContactType;
import com.feedback.feedback.enums.SortDirection;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import org.springframework.data.jpa.repository.support.QuerydslRepositorySupport;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FeedbackDSLRepository extends QuerydslRepositorySupport {

    private static final QFeedback feedback = QFeedback.feedback;

    public FeedbackDSLRepository() {
        super(Feedback.class);
    }

    public List<Feedback> getFeedbacks(ContactType contactType, SortDirection sortDirection) {
        return from(feedback)
                .where(getContactTypePredicate(contactType))
                .orderBy(resolveSortDirection(sortDirection))
                .fetch();
    }

    private Predicate getContactTypePredicate(ContactType contactType) {
        return contactType == null ? null : feedback.contactType.eq(contactType);
    }

    private OrderSpecifier resolveSortDirection(SortDirection sortDirection) {
        if (sortDirection == SortDirection.DESC) {
            return feedback.createdAt.desc();
        } else {
            return feedback.createdAt.asc();
        }
    }
}
