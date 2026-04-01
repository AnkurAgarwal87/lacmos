package com.nic.lacmos.dto;

import lombok.Data;

@Data
public class BankDetailsDTO {

	private String address;
    private String accountNo;
    private String pan;
    private String bankName;
    private String rtgsNeftCode;
    private String ifscCode;
    private String accountHolderName;
}
