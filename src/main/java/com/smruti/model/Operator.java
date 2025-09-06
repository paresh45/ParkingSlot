package com.smruti.model;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Operator extends BaseModel {
    private String Name;
    private String email;
    private String mobileNumber;
    private String OperatorEmpId;

}
