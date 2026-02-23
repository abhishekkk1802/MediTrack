package com.airtribe.meditrack.factory;

import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.InsuranceBill;
import com.airtribe.meditrack.entity.RegularBill;

public class BillFactory {
    public static Bill createBill(String type,double amount) {
        return switch (type.toUpperCase()){
            case "INSURANCE" -> new InsuranceBill(amount);
            case "BILL" -> new RegularBill(amount);
            default -> throw new IllegalArgumentException("Invalid type: " + type);
        };
    }
}
