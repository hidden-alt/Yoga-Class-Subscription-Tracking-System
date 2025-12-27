package com.examly.springapp.controller;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.service.MembershipTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {

    @Autowired
    private MembershipTypeService service;

    // CREATE
    @PostMapping
    public ResponseEntity<MembershipType> create(@RequestBody MembershipType type) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(type));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<MembershipType> update(
            @PathVariable Long id,
            @RequestBody MembershipType type) {
        return ResponseEntity.ok(service.update(id, type));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<MembershipType>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<MembershipType> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // DAY 12 — GET BY NAME
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getByName(@PathVariable String name) {
        List<MembershipType> list = service.getByName(name);
        if (list.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }




    // GET BY PRICE RANGE
    @GetMapping("/price")
    public ResponseEntity<List<MembershipType>> getByPriceRange(
            @RequestParam double min,
            @RequestParam double max) {
        return ResponseEntity.ok(service.getByPriceRange(min, max));
    }

    // DAY 12 — GET BY PRICE LESS THAN
    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getByPriceLess(@PathVariable double price) {
        List<MembershipType> list = service.getByPriceLess(price);
        if (list.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }

    // DAY 12 — GET BY DURATION GREATER THAN
    @GetMapping("/duration-greater/{duration}")
    public ResponseEntity<?> getByDurationGreater(@PathVariable int duration) {
        List<MembershipType> list = service.getByDurationGreater(duration);
        if (list.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No membership types found with duration greater than " + duration);
        }
        return ResponseEntity.ok(list);
    }
}
