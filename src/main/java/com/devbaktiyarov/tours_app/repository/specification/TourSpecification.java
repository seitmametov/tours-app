package com.devbaktiyarov.tours_app.repository.specification;

import com.devbaktiyarov.tours_app.dto.TourFilterDto;
import com.devbaktiyarov.tours_app.entity.Tour;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;

public class TourSpecification {

    public static Specification<Tour> withFilters(TourFilterDto filter) {
        return (root, query, cb) -> {
            Predicate predicate = cb.conjunction();

            if (filter == null) {
                return predicate;
            }

            if (filter.getOneDay() != null && filter.getOneDay()) {
                predicate = cb.and(predicate, cb.equal(root.get("duration"), 1));
            }

            if (filter.getLongTerm() != null && filter.getLongTerm()) {
                predicate = cb.and(predicate, cb.greaterThan(root.get("duration"), 1));
            }

            if (filter.getSmallGroup() != null && filter.getSmallGroup()) {
                predicate = cb.and(predicate, cb.lessThanOrEqualTo(root.get("maxGroupSize"), 10));
            }

            if (filter.getBigGroup() != null && filter.getBigGroup()) {
                predicate = cb.and(predicate, cb.greaterThan(root.get("maxGroupSize"), 10));
            }

            if (filter.getGuideIncluded() != null) {
                predicate = cb.and(predicate, cb.equal(root.get("guideIncluded"), filter.getGuideIncluded()));
            }

            if (filter.getWithAccommodation() != null) {
                predicate = cb.and(predicate, cb.equal(root.get("withAccommodation"), filter.getWithAccommodation()));
            }

            if (filter.getWithFood() != null) {
                predicate = cb.and(predicate, cb.equal(root.get("withFood"), filter.getWithFood()));
            }

            if (filter.getDifficulty() != null) {
                predicate = cb.and(predicate, cb.equal(root.get("difficulty"), filter.getDifficulty()));
            }

            if (filter.getRegion() != null) {
                predicate = cb.and(predicate, cb.equal(root.get("region"), filter.getRegion()));
            }


            return predicate;
        };
    }
}
