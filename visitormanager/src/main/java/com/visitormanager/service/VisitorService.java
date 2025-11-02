package com.visitormanager.service;

import com.visitormanager.model.Visitor;
import com.visitormanager.repository.VisitorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class VisitorService {

    @Autowired
    private VisitorRepository visitorRepository;

    // CREATE / UPDATE
    public Visitor saveVisitor(Visitor visitor) {
        // When updating, we don't want to overwrite the check-in time
        if (visitor.getId() != null) {
            Optional<Visitor> existingVisitor = visitorRepository.findById(visitor.getId());
            if (existingVisitor.isPresent()) {
                visitor.setCheckInTime(existingVisitor.get().getCheckInTime());
            }
        }
        return visitorRepository.save(visitor);
    }

    // READ (All)
    public List<Visitor> getAllVisitors() {
        return visitorRepository.findAll();
    }

    // READ (One)
    public Optional<Visitor> getVisitorById(Long id) {
        return visitorRepository.findById(id);
    }

    // DELETE
    public void deleteVisitor(Long id) {
        visitorRepository.deleteById(id);
    }

    // Special logic for "Check Out"
    public Optional<Visitor> checkOutVisitor(Long id) {
        Optional<Visitor> optionalVisitor = visitorRepository.findById(id);
        if (optionalVisitor.isPresent()) {
            Visitor visitor = optionalVisitor.get();
            visitor.setCheckOutTime(LocalDateTime.now());
            visitorRepository.save(visitor);
            return Optional.of(visitor);
        }
        return Optional.empty();
    }
}