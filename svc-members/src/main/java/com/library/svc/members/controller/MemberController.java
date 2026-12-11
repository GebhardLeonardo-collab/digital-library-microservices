package com.library.svc.members.controller;

import com.library.svc.members.model.Member;
import com.library.svc.members.dto.MemberResponse;
import com.library.svc.members.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/members/{id}")
    public ResponseEntity<MemberResponse> getMember(@PathVariable String id) {
        MemberResponse response = memberService.findById(id);
        if (response == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping("/members")
    public ResponseEntity<Member> createMember(@RequestBody Member member) {
        Member created = memberService.create(member);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/members/health")
    public Map<String, String> health() {
        return Map.of("service", "svc-members", "status", "UP");
    }
}