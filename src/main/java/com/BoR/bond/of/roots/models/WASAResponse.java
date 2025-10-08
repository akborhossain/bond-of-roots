package com.BoR.bond.of.roots.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WASAResponse {
    private BillData data;
    private String respCode;
    private String respMsg;
    private String empMsg;
    private String errMsg;
    private String timeStamp;
    private String serviceID;
}