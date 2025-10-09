package com.BoR.bond.of.roots.repo;

import com.BoR.bond.of.roots.entities.MemberInfo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.HashMap;
import java.util.Map;

@Repository
public class memberRepo {
    private final JdbcTemplate jdbcTemplate;
    private SimpleJdbcCall createMember;
    private SimpleJdbcCall updateMember;
    private  SimpleJdbcCall getMember;

    public memberRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.createMember = new SimpleJdbcCall(jdbcTemplate)
                .withCatalogName("member")
                .withProcedureName("id");
        this.updateMember = new SimpleJdbcCall(jdbcTemplate)
                .withCatalogName("member")
                .withProcedureName("update");
        this.getMember = new SimpleJdbcCall(jdbcTemplate)
                .withCatalogName("member")
                .withProcedureName("get");
    }
    public long createMember(MemberInfo member) {
        try {
            Map<String, Object> inParams = new HashMap<>();
            inParams.put("FullName", member.getFullName());
            inParams.put("FatherName", member.getFatherName());
            inParams.put("MotherName", member.getMotherName());
            inParams.put("DateOfBirth", member.getDateOfBirth());
            inParams.put("NID", member.getNid());
            inParams.put("Mobile", member.getMobile());
            inParams.put("Email", member.getEmail());
            inParams.put("Address", member.getAddress());
            inParams.put("MonthlyDeposit", member.getMonthlyDeposit());
            inParams.put("JoiningDate", member.getJoiningDate());
            inParams.put("Comments", member.getComments());
            Map<String, Object> result = createMember.execute(inParams);
            Object memberNoResult= result.get("MemberNo");;
            if (memberNoResult instanceof Number) {
                return ((Number) memberNoResult).longValue();
            } else {
                throw new IllegalStateException("Stored procedure did not return a valid 'MemberNo'. Returned: " + memberNoResult);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public MemberInfo getMember(long memberNo) {
        try {
            Map<String, Object> inParams = new HashMap<>();
            inParams.put("MemberNo", memberNo);
            Map<String, Object> result = getMember.execute(inParams);

            // Extract the values from the result map
            MemberInfo member = new MemberInfo();
            member.setId((Integer) result.get("id"));
            member.setMemberNo((Long) result.get("MemberNo"));
            member.setFullName((String) result.get("FullName"));
            member.setFatherName((String) result.get("FatherName"));
            member.setMotherName((String) result.get("MotherName"));
            member.setDateOfBirth(((Date) result.get("DateOfBirth")).toLocalDate()); // or LocalDate, depending on your MemberInfo class
            member.setNid((String) result.get("NID"));
            member.setMobile((String) result.get("Mobile"));
            member.setEmail((String) result.get("Email"));
            member.setAddress((String) result.get("Address"));
            member.setMonthlyDeposit((BigDecimal) result.get("MonthlyDeposit")); // or Double, depending on your MemberInfo class
            member.setJoiningDate(((Date) result.get("JoiningDate")).toLocalDate());
            member.setComments((String) result.get("Comments"));
            member.setIsAgreed((Boolean) result.get("IsAgreed"));
            member.setCreatedAt(((Date) result.get("CreatedAt")).toLocalDate().atStartOfDay());

            return member;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
