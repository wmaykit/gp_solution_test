package by.gp_solution.gp_solution_test_task.repository.impl;

import by.gp_solution.gp_solution_test_task.repository.HotelCustomRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class HotelCustomRepositoryImpl implements HotelCustomRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Map<String, Long> getCountByParam(String param) {
        String jpql;

        if ("amenities".equals(param)) {
            jpql = "SELECT a, COUNT(h) FROM Hotel h JOIN h.amenities a GROUP BY a";
        } else {
            String path = (param.equals("city") || param.equals("country"))
                    ? "address." + param : param;
            jpql = "SELECT h." + path + ", COUNT(h) FROM Hotel h GROUP BY h." + path;
        }

        List<Object[]> results = em.createQuery(jpql, Object[].class).getResultList();

        return results.stream()
                .collect(Collectors.toMap(
                        row -> String.valueOf(row[0]),
                        row -> (Long) row[1]
                ));
    }
}