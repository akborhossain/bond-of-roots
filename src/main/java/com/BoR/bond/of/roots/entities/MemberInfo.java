package com.BoR.bond.of.roots.entities;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "memberinfo")
public class MemberInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    // Computed column: MemberNo is generated from JoiningDate + Id
    // Not directly insertable/updatable, so we mark it read-only
    @Column(name = "MemberNo", insertable = false, updatable = false)
    private Long memberNo;
    @Column(name = "FullName", nullable = false, length = 150)
    private String fullName;
    @Column(name = "FatherName", length = 150)
    private String fatherName;
    @Column(name = "MotherName", length = 150)
    private String motherName;
    @Column(name = "DateOfBirth")
    private LocalDate dateOfBirth;
    @Column(name = "NID", length = 50)
    private String nid;
    @Column(name = "Mobile", length = 50)
    private String mobile;
    @Column(name = "Email", length = 150)
    private String email;
    @Column(name = "Address", length = 255)
    private String address;
    @Column(name = "MonthlyDeposit", precision = 18, scale = 2)
    private BigDecimal monthlyDeposit;
    @Column(name = "JoiningDate")
    private LocalDate joiningDate;
    @Column(name = "Comments", length = 255)
    private String comments;
    @Column(name = "IsAgreed")
    private Boolean isAgreed;
    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

}