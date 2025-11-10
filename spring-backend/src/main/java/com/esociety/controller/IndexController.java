package com.esociety.controller;

import com.esociety.model.Visit;
import com.esociety.repository.SocietyRepository;
import com.esociety.repository.UserRepository;
import com.esociety.repository.VisitRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class IndexController {

    private final VisitRepository visitRepository;
    private final SocietyRepository societyRepository;
    private final UserRepository userRepository;

    public IndexController(VisitRepository visitRepository, SocietyRepository societyRepository, UserRepository userRepository) {
        this.visitRepository = visitRepository;
        this.societyRepository = societyRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/stats")
    public ResponseEntity<?> stats() {
        List<Visit> visits = visitRepository.findAll();
        Visit v = visits.isEmpty() ? visitRepository.save(new Visit()) : visits.get(0);
        v.setCount(v.getCount() + 1);
        visitRepository.save(v);

        var societies = societyRepository.findAll();
        Set<String> cities = societies.stream()
                .map(s -> s.getSocietyAddress().getCity().toLowerCase())
                .collect(Collectors.toSet());

        long users = userRepository.count();

        return ResponseEntity.ok(
                java.util.Map.of(
                        "city", cities.size(),
                        "society", societies.size(),
                        "user", users,
                        "visit", v.getCount()
                )
        );
    }
}




