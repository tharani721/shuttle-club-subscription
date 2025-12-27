package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @Autowired
    private MemberRepository memberRepository;

    // Day 10 - Create Member
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Member createMember(@RequestBody Member member) {
        return memberRepository.save(member);
    }

    // Day 10 - Get Member By ID (FIXED)
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Member getMember(@PathVariable("id") Long id) {
        return memberRepository.findById(id).get();
    }

    // Day 10 - Update Member
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Member updateMember(@PathVariable("id") Long id, @RequestBody Member member) {
        member.setId(id);
        return memberRepository.save(member);
    }

    // Day 9 - Pagination
    @GetMapping("/page/{page}/{size}")
    public List<Member> getMembersByPagination(@PathVariable int page, @PathVariable int size) {
        if (size > 5) size = 5;
        Pageable pageable = PageRequest.of(page, size);
        return memberRepository.findAll(pageable).getContent();
    }
}