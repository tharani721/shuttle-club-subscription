package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {

    @Autowired
    private MembershipTypeRepository membershipTypeRepository;

    @PostMapping
    public ResponseEntity<MembershipType> createMembershipType(@RequestBody MembershipType membershipType) {
        MembershipType saved = membershipTypeRepository.save(membershipType);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<MembershipType> getAllMembershipTypes() {
        return membershipTypeRepository.findAll();
    }

    @GetMapping("/{id}")
    public MembershipType getMembershipTypeById(@PathVariable Long id) {
        return membershipTypeRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public MembershipType updateMembershipType(@PathVariable Long id, @RequestBody MembershipType membershipType) {
        membershipType.setTypeId(id);
        return membershipTypeRepository.save(membershipType);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<?> getMembershipTypesByName(@PathVariable String name) {
        List<MembershipType> list = membershipTypeRepository.findByTypeName(name);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/price")
    public List<MembershipType> getMembershipTypesByPriceRange(@RequestParam double min, @RequestParam double max) {
        return membershipTypeRepository.findByPriceBetween(min, max);
    }

    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getMembershipTypesByPriceLessThan(@PathVariable double price) {
        List<MembershipType> list = membershipTypeRepository.findByPriceLessThan(price);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/duration-greater/{duration}")
    public ResponseEntity<?> getMembershipTypesByDurationGreaterThan(@PathVariable int duration) {
        List<MembershipType> list = membershipTypeRepository.findByDurationInMonthsGreaterThan(duration);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found with duration greater than " + duration);
        }
        return ResponseEntity.ok(list);
    }
}