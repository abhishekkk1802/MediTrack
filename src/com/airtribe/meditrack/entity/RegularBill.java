package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;

public class RegularBill extends Bill {

    public RegularBill(Double amount) {
        super(amount);
    }

    @Override
    public double generateBill(){
        return amount + (amount * Constants.TAX_RATE);
    }
}
