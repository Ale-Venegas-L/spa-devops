package cl.spa.backend.controller;

import cl.spa.backend.model.Plan;
import cl.spa.backend.repo.PlanRepo;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Ale
 */
@RestController
@RequestMapping("/api/planes")
@CrossOrigin("*")
public class PlanController {
     private final PlanRepo repository;

    public PlanController(PlanRepo repository) {
        this.repository = repository;
    }
    
    @GetMapping
    public List<Plan> getPlanes(){
        return repository.findAll();
    }
}
