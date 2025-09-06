package com.smruti.model;

import java.util.Date;

public class Bill extends BaseModel {
    private String invoiceNumber;
    private int Amount;
    private Date exitTime;
    private Operator operator;
    private Gate gate;
    private BillStatus status;
    private List<Payments> payment;
}
