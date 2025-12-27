package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/memberships")
public class MembershipController {

    @GetMapping("/{id}")
    public String getMembership(@PathVariable int id) {
        return "Membership " + id;
    }
}
