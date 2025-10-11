package com.BoR.bond.of.roots.repo;

import com.BoR.bond.of.roots.entities.MemberInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class memberRepo {
    @Autowired
    private final JdbcTemplate jdbcTemplate;
    private SimpleJdbcCall createMember;
    private SimpleJdbcCall updateMember;
    private  SimpleJdbcCall getMember;

    public memberRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.createMember = new SimpleJdbcCall(jdbcTemplate)
                .withCatalogName("MemberInfo")
                .withProcedureName("CreateMemberInfo");
        this.updateMember = new SimpleJdbcCall(jdbcTemplate)
                .withSchemaName("MemberInfo")
                .withProcedureName("UpdateMemberInfo")
                .returningResultSet("#result-set-1", new MemberRowMapper());

        this.getMember = new SimpleJdbcCall(jdbcTemplate)
                .withSchemaName("MemberInfo")
                .withProcedureName("GetMemberInfo")
                .declareParameters(
                        new SqlParameter("@MemberNo", Types.BIGINT)
                )
                .returningResultSet("result", new MemberRowMapper());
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
            inParams.put("IsAgreed", member.getIsAgreed());

            // execute stored procedure
            Map<String, Object> result = createMember.execute(inParams);

            // read the MemberNo from resultset (#result-set-1)
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> rows = (List<Map<String, Object>>) result.get("#result-set-1");

            if (rows == null || rows.isEmpty()) {
                throw new IllegalStateException("Stored procedure did not return a MemberNo");
            }

            Object memberNoResult = rows.get(0).get("MemberNo");
            if (memberNoResult instanceof Number) {
                return ((Number) memberNoResult).longValue();
            } else {
                throw new IllegalStateException("Invalid MemberNo returned: " + memberNoResult);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error creating member: " + e.getMessage(), e);
        }
    }

    public MemberInfo getMember(long memberNo) {
        Map<String, Object> result = getMember.execute(Map.of("MemberNo", memberNo));

        @SuppressWarnings("unchecked")
        List<MemberInfo> members = (List<MemberInfo>) result.get("result");

        if (members == null || members.isEmpty()) {
            return null;
        }

        return members.get(0);
    }
    public MemberInfo updateMember(MemberInfo member) {
        try {
            Map<String, Object> inParams = new HashMap<>();
            inParams.put("MemberNo", member.getMemberNo());
            inParams.put("FullName", member.getFullName());
            inParams.put("FatherName", member.getFatherName());
            inParams.put("MotherName", member.getMotherName());
            inParams.put("DateOfBirth", member.getDateOfBirth());
            inParams.put("NID", member.getNid());
            inParams.put("Mobile", member.getMobile());
            inParams.put("Email", member.getEmail());
            inParams.put("Address", member.getAddress());
            inParams.put("MonthlyDeposit", member.getMonthlyDeposit());
            inParams.put("Comments", member.getComments());
            inParams.put("IsAgreed", member.getIsAgreed());

            // Execute stored procedure
            Map<String, Object> result = updateMember.execute(inParams);

            // The SP returns a result set; map it back to MemberInfo
            @SuppressWarnings("unchecked")
            List<MemberInfo> members = (List<MemberInfo>) result.get("#result-set-1");

            if (members == null || members.isEmpty()) {
                return null;
            }
            return members.get(0);
        } catch (Exception e) {
            throw new RuntimeException("Error updating member: " + e.getMessage(), e);
        }
    }
    private static class MemberRowMapper implements RowMapper<MemberInfo> {
        @Override
        public MemberInfo mapRow(ResultSet rs, int rowNum) throws SQLException {
            MemberInfo m = new MemberInfo();
            m.setId(rs.getInt("Id"));
            m.setMemberNo(rs.getLong("MemberNo"));
            m.setFullName(rs.getString("FullName"));
            m.setFatherName(rs.getString("FatherName"));
            m.setMotherName(rs.getString("MotherName"));

            java.sql.Date dob = rs.getDate("DateOfBirth");
            if (dob != null) m.setDateOfBirth(dob.toLocalDate());

            m.setNid(rs.getString("NID"));
            m.setMobile(rs.getString("Mobile"));
            m.setEmail(rs.getString("Email"));
            m.setAddress(rs.getString("Address"));
            m.setMonthlyDeposit(rs.getBigDecimal("MonthlyDeposit"));

            java.sql.Date joiningDate = rs.getDate("JoiningDate");
            if (joiningDate != null) m.setJoiningDate(joiningDate.toLocalDate());

            m.setComments(rs.getString("Comments"));
            m.setIsAgreed(rs.getBoolean("IsAgreed"));

            java.sql.Timestamp created = rs.getTimestamp("CreatedAt");
            if (created != null) m.setCreatedAt(created.toLocalDateTime());

            return m;
        }
    }
}
