package com.smruti.strategy;

import com.smruti.DTOs.PaymentType;

public class PayMentFactory {
    public static  PayMentStrategy findPaymentMethod(PaymentType paymentType) {
        if(paymentType.equals(PaymentType.PARTIAL)){
            return new PartialPayment();
        } else if (paymentType.equals(PaymentType.FULL)) {
            return  new FullPayment();
        }
        return null;
    }
}
