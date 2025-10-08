package com.BoR.bond.of.roots.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BillRequest {
    private String accountNumber;
    private String billMonth;
    private String billYear;
}