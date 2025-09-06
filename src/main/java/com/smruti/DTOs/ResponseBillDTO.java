package com.smruti.DTOs;

import com.smruti.model.Bill;
import com.smruti.model.Payments;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ResponseBillDTO {
    private Bill bill;
    private PaymentStatus paymentstatus;
}
