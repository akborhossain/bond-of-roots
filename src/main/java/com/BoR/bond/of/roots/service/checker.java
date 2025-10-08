package com.BoR.bond.of.roots.service;

import com.BoR.bond.of.roots.models.WASAResponse;
import com.BoR.bond.of.roots.repo.checkrepo;
import org.springframework.stereotype.Service;

@Service
public class checker {
    private checkrepo check;
    public checker(checkrepo checkrepo){
        this.check = checkrepo;
    }
    public WASAResponse getBillDetails(Object requestData) throws Exception {
        return check.getBillDetails(requestData);
    }
}
