package com.BoR.bond.of.roots.controllers;

import com.BoR.bond.of.roots.models.BillRequest;
import com.BoR.bond.of.roots.models.WASAResponse;
import com.BoR.bond.of.roots.service.checker;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/check")
public class check {
    private checker checker;
    public check( checker checker ) {
        this.checker = checker;
    }
    @PostMapping("/bill")
    public WASAResponse check(@RequestBody BillRequest billRequest) throws Exception {
        Map<String, Object> requestData = new HashMap<>();
        requestData.put("channelID", "PG");
        requestData.put("refNo", "10174110");

        // Create nested data as a Map
        Map<String, String> data = new HashMap<>();
        data.put("AccountNo", billRequest.getAccountNumber());
        data.put("billMonth", billRequest.getBillMonth() + billRequest.getBillYear());
        requestData.put("data", data);
        WASAResponse response = checker.getBillDetails(requestData);
        return response;

    }

}
