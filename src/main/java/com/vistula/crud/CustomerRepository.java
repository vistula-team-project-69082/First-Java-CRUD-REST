package com.vistula.crud;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

// Spring creates the database code (save, findAll, findById, delete...) for us
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Finds customers whose first name OR last name contains the text (ignoring upper/lower case)
    List<Customer> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);
}
