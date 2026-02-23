package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.interfaces.Payable;

public abstract class Bill implements Payable {

    protected Double amount;

    public Bill(Double amount){
        this.amount = amount;
    }

    public abstract double generateBill();

    @Override
    public double pay() {
        return generateBill();
    }
}
