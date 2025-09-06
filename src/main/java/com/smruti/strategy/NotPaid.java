package com.smruti.strategy;

import com.smruti.DTOs.PaymentType;
import com.smruti.model.Payments;

import java.util.List;

public class NotPaid implements PayMentStrategy {

    @Override
    public List<Payments> payMent(PaymentType paymentType, int cashpayment, int upi) {
        return List.of();
    }
}
