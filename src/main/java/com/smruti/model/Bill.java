package com.smruti.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Bill extends BaseModel {
    private String invoiceNumber;
    private int Amount;
    private Date exitTime;
    private Operator operator;
    private Gate gate;
    private BillStatus status;
    private List<Payments> payment;
}
