package com.BoR.bond.of.roots.controllers;

import com.BoR.bond.of.roots.entities.PaymentTransaction;
import com.BoR.bond.of.roots.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;
    @PostMapping("/create")
    public PaymentTransaction create(@RequestBody PaymentTransaction payment) {
        return paymentService.create(payment);
    }
    @GetMapping("/{transactionID}")
    public PaymentTransaction getByTransactionID(@PathVariable String transactionID) {
        return paymentService.getByTransactionID(transactionID);
    }

    @GetMapping("/search")
    public List<PaymentTransaction> search(
            @RequestParam String column,
            @RequestParam String value) {
        return paymentService.search(column, value);
    }

    @PutMapping("/update")
    public PaymentTransaction update(@RequestBody PaymentTransaction payment) {
        return paymentService.update(payment);
    }
}
