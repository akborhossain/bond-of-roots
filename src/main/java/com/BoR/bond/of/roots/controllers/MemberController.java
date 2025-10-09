package com.BoR.bond.of.roots.controllers;

import com.BoR.bond.of.roots.entities.MemberInfo;
import com.BoR.bond.of.roots.service.MemberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/member")
public class MemberController {
    private MemberService memberService;
    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }
    @GetMapping
    public MemberInfo getMemberInfo(Long memberNo) {
        return memberService.getMember(memberNo);
    }
    @GetMapping("/c")
    public ResponseEntity<String> getMembers(Long memberNo) {
        return (ResponseEntity<String>) memberService.getMemberInfo(memberNo);
    }
}
