package com.smruti.DTOs;

import com.smruti.model.Gate;
import com.smruti.model.Operator;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestBillDTO {
    private String ticketNumber;
    private String vehicleNumber;
    private String GateNumber;
    private Date ExitTime;
    private String operatorEmpID;
    private PaymentType TypeOFPayment;
    private int online;
    private int offline;
}
