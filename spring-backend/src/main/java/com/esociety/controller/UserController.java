package com.esociety.controller;

import com.esociety.model.User;
import com.esociety.model.UserComplaint;
import com.esociety.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository userRepository;
    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<User> list(@RequestParam(value = "societyName", required = false) String societyName) {
        if (societyName == null || societyName.isBlank()) return userRepository.findAll();
        return userRepository.findBySocietyName(societyName);
    }

    @PostMapping("/{id}/complaints")
    public ResponseEntity<User> addComplaint(@PathVariable String id, @RequestBody @Valid UserComplaint complaint) {
        return userRepository.findById(id)
                .map(u -> {
                    u.getComplaints().add(complaint);
                    return ResponseEntity.ok(userRepository.save(u));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/validation")
    public ResponseEntity<User> setValidation(@PathVariable String id, @RequestParam("state") String state) {
        return userRepository.findById(id)
                .map(u -> {
                    u.setValidation(state);
                    return ResponseEntity.ok(userRepository.save(u));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}





