package com.visitormanager.repository;

import com.visitormanager.model.Visitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VisitorRepository extends JpaRepository<Visitor, Long> {
    // JpaRepository gives us methods like:
    // save(), findById(), findAll(), deleteById(), ...
    // We don't need to write any code here!
}