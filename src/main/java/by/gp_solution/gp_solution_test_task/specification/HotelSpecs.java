package by.gp_solution.gp_solution_test_task.specification;

import by.gp_solution.gp_solution_test_task.entity.Hotel;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class HotelSpecs {

    public static Specification<Hotel> withFilters(String name, String brand, String city, String country, List<String> amenities) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (StringUtils.hasText(name)) {
                predicates.add(cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            }

            if (StringUtils.hasText(brand)) {
                predicates.add(cb.equal(cb.lower(root.get("brand")), brand.toLowerCase()));
            }

            if (StringUtils.hasText(city)) {
                predicates.add(cb.equal(cb.lower(root.get("address").get("city")), city.toLowerCase()));
            }

            if (StringUtils.hasText(country)) {
                predicates.add(cb.equal(cb.lower(root.get("address").get("country")), country.toLowerCase()));
            }

            if (!CollectionUtils.isEmpty(amenities)) {
                for (String amenity : amenities) {
                    Join<Hotel, String> join = root.join("amenities");
                    predicates.add(cb.equal(cb.lower(join), amenity.toLowerCase()));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}