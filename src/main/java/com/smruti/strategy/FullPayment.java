package com.smruti.strategy;

import com.smruti.DTOs.PaymentType;
import com.smruti.model.ModeOfPayment;
import com.smruti.model.PaymentStatus;
import com.smruti.model.Payments;

import java.util.List;

public class FullPayment implements PayMentStrategy {


    @Override
    public List<Payments> payMent(PaymentType paymentType, int cashpayment, int upi) {
        return List.of(FullPayment(cashpayment));
    }

    Payments FullPayment(int cashpayment) {
        return Payments.builder().modePayment(ModeOfPayment.CASH).amount(cashpayment).paymentStatus(PaymentStatus.SUCCESS).build();
    }
}
