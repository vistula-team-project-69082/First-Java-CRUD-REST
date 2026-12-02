package com.vistula.crud;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// GET /api/info -> information about the application (no login needed)
@RestController
public class InfoController {

    @GetMapping("/api/info")
    public Map<String, String> info() {
        return Map.of(
                "studentId", "69082",
                "applicationName", "First-Java-CRUD-REST",
                "version", "1.0.0"
        );
    }
}
