package com.youtube.jwt.service;

import com.youtube.jwt.entity.User;
import org.springframework.data.jpa.domain.Specification;

import javax.persistence.criteria.Predicate;

public class UserSpecification {

    public static Specification<User> nameContains(String name) {
        return (root, query, cb) -> {

            if (name == null || name.trim().isEmpty()) {
                return cb.conjunction();
            }

            String pattern = "%" + name.toLowerCase() + "%";

            Predicate userNamePredicate =
                    cb.like(cb.lower(root.get("userName")), pattern);
            return cb.or(userNamePredicate);
        };
    }
}
