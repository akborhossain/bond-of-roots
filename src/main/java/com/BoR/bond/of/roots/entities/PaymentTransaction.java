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
@Table(name = "PaymentTransactions")
public class PaymentTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "MemberNo", nullable = false)
    private String memberNo;
    @Column(name = "PaymentDate")
    private LocalDate paymentDate;
    @Column(name = "PaymentMethod")
    private String paymentMethod;
    @Column(name = "TransactionID")
    private String transactionId;
    @Column(name = "Month")
    private String month;
    @Column(name = "ReceiverMumber") // Consider renaming in DB to receiverMemberNo
    private String receiverMumber;
    @Column(name = "Amount")
    private BigDecimal amount;
    @Column(name = "RecipientMemberNo")
    private String recipientMemberNo;
    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;
}

