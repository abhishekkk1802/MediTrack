package com.airtribe.meditrack.entity;

public class InsuranceBill extends Bill {

    public InsuranceBill(double amount) {
        super(amount);
    }

    @Override
    public double generateBill() {
        return amount + amount * 0.8;
    }
}
