package com.esociety.controller;

import com.esociety.model.Visit;
import com.esociety.repository.VisitRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visits")
public class VisitController {
    private final VisitRepository visitRepository;
    public VisitController(VisitRepository visitRepository) {
        this.visitRepository = visitRepository;
    }

    @GetMapping
    public List<Visit> list() { return visitRepository.findAll(); }

    @PostMapping("/increment")
    public ResponseEntity<Visit> increment() {
        var all = visitRepository.findAll();
        var v = all.isEmpty() ? new Visit() : all.get(0);
        v.setCount(v.getCount() + 1);
        return ResponseEntity.ok(visitRepository.save(v));
    }
}




