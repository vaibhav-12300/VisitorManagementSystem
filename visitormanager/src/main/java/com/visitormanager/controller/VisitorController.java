package com.visitormanager.controller;

import com.visitormanager.model.Visitor;
import com.visitormanager.service.VisitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;

@Controller
public class VisitorController {

    @Autowired
    private VisitorService visitorService;

    // READ: Show all visitors (main page)
    @GetMapping("/visitors")
    public String viewVisitorsPage(Model model) {
        model.addAttribute("listVisitors", visitorService.getAllVisitors());
        return "visitors"; // This will look for 'visitors.html'
    }

    // CREATE: Show the form for adding a new visitor
    @GetMapping("/visitors/new")
    public String showNewVisitorForm(Model model) {
        Visitor visitor = new Visitor();
        model.addAttribute("visitor", visitor);
        return "add-visitor"; // 'add-visitor.html'
    }

    // CREATE: Process the form submission
    @PostMapping("/visitors/save")
    public String saveVisitor(@ModelAttribute("visitor") Visitor visitor) {
        visitorService.saveVisitor(visitor);
        return "redirect:/visitors";
    }

    // UPDATE: Show the form to edit an existing visitor
    @GetMapping("/visitors/edit/{id}")
    public String showEditVisitorForm(@PathVariable("id") Long id, Model model) {
        Optional<Visitor> visitor = visitorService.getVisitorById(id);
        if (visitor.isPresent()) {
            model.addAttribute("visitor", visitor.get());
            return "edit-visitor"; // 'edit-visitor.html'
        } else {
            return "redirect:/visitors";
        }
    }

    // UPDATE: Process the "Check Out" action
    @GetMapping("/visitors/checkout/{id}")
    public String checkOutVisitor(@PathVariable("id") Long id) {
        visitorService.checkOutVisitor(id);
        return "redirect:/visitors";
    }

    // DELETE: Delete a visitor
    @GetMapping("/visitors/delete/{id}")
    public String deleteVisitor(@PathVariable("id") Long id) {
        visitorService.deleteVisitor(id);
        return "redirect:/visitors";
    }

    // Add a root redirect to the main page
    @GetMapping("/")
    public String home() {
        return "redirect:/visitors";
    }
}