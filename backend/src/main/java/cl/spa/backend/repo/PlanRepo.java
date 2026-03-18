package cl.spa.backend.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import cl.spa.backend.model.Plan;
/**
 *
 * @author Ale
 */
public interface PlanRepo extends JpaRepository<Plan, Long>{
    
}
