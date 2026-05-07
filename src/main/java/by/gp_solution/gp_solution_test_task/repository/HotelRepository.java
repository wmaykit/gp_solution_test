package by.gp_solution.gp_solution_test_task.repository;

import by.gp_solution.gp_solution_test_task.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepository extends
        JpaRepository<Hotel, Long>,
        JpaSpecificationExecutor<Hotel>,
        HotelCustomRepository {
}