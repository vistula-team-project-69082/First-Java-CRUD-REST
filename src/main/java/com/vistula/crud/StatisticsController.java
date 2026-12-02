package com.vistula.crud;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// GET /api/customers/statistics -> number of customers + who added this endpoint
@RestController
public class StatisticsController {

    private final CustomerRepository repository;

    public StatisticsController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/customers/statistics")
    public Map<String, Object> statistics() {
        return Map.of(
                "totalCustomers", repository.count(), // counted from the database, not hardcoded
                "contributorStudentId", "69082"
        );
    }
}
