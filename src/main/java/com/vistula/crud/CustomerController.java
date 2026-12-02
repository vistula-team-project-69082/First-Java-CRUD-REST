package com.vistula.crud;

import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// REST API for customers. All answers are in JSON.
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository) {
        this.repository = repository;
    }

    // GET /api/customers            -> all customers (200)
    // GET /api/customers?name=John  -> customers filtered by name (200)
    @GetMapping
    public List<Customer> getAll(@RequestParam(required = false) String name) {
        if (name == null || name.isBlank()) {
            return repository.findAll();
        }
        return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
    }

    // GET /api/customers/{id} -> one customer (200) or 404 Not Found
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return repository.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(notFound(id));
    }

    // POST /api/customers -> create a customer (201 Created) or 400 Bad Request
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Customer customer) {
        String error = validate(customer);
        if (error != null) {
            return badRequest(error);
        }
        customer.setId(null); // the database creates the ID
        Customer saved = repository.save(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/customers/{id} -> update a customer (200), 400 or 404
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Customer data) {
        String error = validate(data);
        if (error != null) {
            return badRequest(error);
        }
        return repository.findById(id)
                .<ResponseEntity<?>>map(customer -> {
                    customer.setFirstName(data.getFirstName());
                    customer.setLastName(data.getLastName());
                    customer.setEmail(data.getEmail());
                    return ResponseEntity.ok(repository.save(customer));
                })
                .orElse(notFound(id));
    }

    // DELETE /api/customers/{id} -> 204 No Content or 404 Not Found
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return notFound(id);
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ---------- Helpers ----------

    // Returns an error message, or null if the data is OK
    private String validate(Customer c) {
        if (c == null) return "Request body is missing";
        if (c.getFirstName() == null || c.getFirstName().isBlank()) return "firstName is required";
        if (c.getLastName() == null || c.getLastName().isBlank()) return "lastName is required";
        if (c.getEmail() == null || !c.getEmail().contains("@")) return "email must be a valid email address";
        return null;
    }

    private ResponseEntity<?> notFound(Long id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Customer with id " + id + " not found"));
    }

    private ResponseEntity<?> badRequest(String message) {
        return ResponseEntity.badRequest().body(Map.of("error", message));
    }
}
