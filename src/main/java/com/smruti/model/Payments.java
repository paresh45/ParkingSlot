package com.smruti.model;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Payments  extends BaseModel{
    private int amount;
    private PaymentStatus paymentStatus;
    private ModeOfPayment modePayment;
    private Data time;
    private String RefrenceNUmber;
}
