package by.gp_solution.gp_solution_test_task.repository;

import java.util.Map;

public interface HotelCustomRepository {
    Map<String, Long> getCountByParam(String param);
}