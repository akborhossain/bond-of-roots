package com.BoR.bond.of.roots.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BillData {
    private String errorCode;
    private String errorMsg;
    private String consumerName;
    private String billNo;
    private String billMonth;
    private String billAmount;
    private String waterBillAmount;
    private String vatAmount;
    private String surchargeAmount;
    private String totalAmount;
    private String billDueDate;
    private String queryTime;
    private String amountBreakdown;
}
