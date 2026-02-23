package com.airtribe.meditrack.entity;

import java.time.LocalDate;

public class BillSummary {

    private final int billId;
    private final int totalAmount;
    private final LocalDate date;

    public BillSummary(int billId, int totalAmount, LocalDate date, int totalAmount1, LocalDate date1) {
        this.billId = billId;
        this.totalAmount = totalAmount1;
        this.date = date1;
    }

    public int getBillId(){
        return billId;
    }

    public int getTotalAmount(){
        return totalAmount;
    }

    public LocalDate getDate(){
        return date;
    }
}
