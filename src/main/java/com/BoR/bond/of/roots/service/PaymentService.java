package com.BoR.bond.of.roots.service;

import com.BoR.bond.of.roots.entities.PaymentTransaction;
import com.BoR.bond.of.roots.repo.PaymentRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class PaymentService {
    private PaymentRepo paymentRepo;
    public PaymentService(PaymentRepo paymentRepo){
        this.paymentRepo = paymentRepo;
    }
    public PaymentTransaction create(PaymentTransaction payment) {
        return paymentRepo.create(payment);
    }
    public PaymentTransaction getByTransactionID(String transactionID){
        return  paymentRepo.getByTransactionID(transactionID);
    }
    public List<PaymentTransaction> search(String column,String value){
        return paymentRepo.search(column,value);
    }
    public PaymentTransaction update(PaymentTransaction payment) {
        return paymentRepo.update(payment);
    }
}
