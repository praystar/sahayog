package com.esociety.controller;

import com.esociety.model.Society;
import com.esociety.model.SocietyContacts;
import com.esociety.model.SocietyMaintenance;
import com.esociety.model.SocietyNotice;
import com.esociety.repository.SocietyRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/societies")
public class SocietyController {
    private final SocietyRepository societyRepository;
    public SocietyController(SocietyRepository societyRepository) {
        this.societyRepository = societyRepository;
    }

    @GetMapping
    public List<Society> list() {
        return societyRepository.findAll();
    }

    @GetMapping("/{name}")
    public ResponseEntity<Society> get(@PathVariable("name") String name) {
        return societyRepository.findBySocietyName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{name}/contacts")
    public ResponseEntity<Society> updateContacts(@PathVariable String name, @RequestBody @Valid SocietyContacts contacts) {
        return societyRepository.findBySocietyName(name)
                .map(s -> {
                    s.setEmergencyContacts(contacts);
                    return ResponseEntity.ok(societyRepository.save(s));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{name}/maintenance")
    public ResponseEntity<Society> updateMaintenance(@PathVariable String name, @RequestBody @Valid SocietyMaintenance maintenance) {
        return societyRepository.findBySocietyName(name)
                .map(s -> {
                    s.setMaintenanceBill(maintenance);
                    return ResponseEntity.ok(societyRepository.save(s));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{name}/notices")
    public ResponseEntity<Society> addNotice(@PathVariable String name, @RequestBody @Valid SocietyNotice notice) {
        return societyRepository.findBySocietyName(name)
                .map(s -> {
                    s.getNoticeboard().add(notice);
                    return ResponseEntity.ok(societyRepository.save(s));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}





