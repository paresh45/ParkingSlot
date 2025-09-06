package com.smruti.strategy;

import com.smruti.DTOs.PaymentType;
import com.smruti.model.ModeOfPayment;
import com.smruti.model.PaymentStatus;
import com.smruti.model.Payments;

import java.util.List;

public class PartialPayment implements  PayMentStrategy {
    @Override
    public List<Payments> payMent(PaymentType paymentType,int cashPayment,int UPI) {
        Payments cashPayment1 = cashpayment(cashPayment);
        Payments UPIPayment =  UPIPayment(UPI);
        return List.of(cashPayment1,UPIPayment);
    }
    public Payments cashpayment(int cashPayment) {
        return Payments.builder().modePayment(ModeOfPayment.CASH).amount(cashPayment).paymentStatus(PaymentStatus.SUCCESS).build();
    }
    public Payments UPIPayment(int UPI) {
        return Payments.builder().modePayment(ModeOfPayment.UPI).amount(UPI).paymentStatus(PaymentStatus.SUCCESS).build();
    }
}
