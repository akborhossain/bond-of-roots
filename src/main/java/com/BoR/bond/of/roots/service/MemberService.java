package com.BoR.bond.of.roots.service;

import com.BoR.bond.of.roots.entities.MemberInfo;
import com.BoR.bond.of.roots.repo.memberRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MemberService {
    private memberRepo memberRepo;
    public MemberService(memberRepo memberRepo) {
        this.memberRepo = memberRepo;
    }
    public MemberInfo getMember(Long memberNo) {
        return memberRepo.getMember(memberNo);
    }

    public List<Map<String, Object>> getMemberInfo(long memberNo) {
        return memberRepo.getMemberInfo(memberNo);
    }
}
