package com.BoR.bond.of.roots.controllers;

import com.BoR.bond.of.roots.entities.MemberInfo;
import com.BoR.bond.of.roots.service.MemberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    @PutMapping
    public MemberInfo updateMember(@RequestBody MemberInfo member) {
        return memberService.updateMember(member);
    }
    @PostMapping
    public long createMember(@RequestBody MemberInfo member) {
        return memberService.createMember(member);
    }

}
