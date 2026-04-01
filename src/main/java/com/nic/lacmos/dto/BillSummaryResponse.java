package com.nic.lacmos.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BillSummaryResponse {

	private Long srNo;
    private String courtTypeCode;
    private String advocateTypeCode;
    private BigDecimal professionalFee;
    private BigDecimal perAddlAppearanceFee;
    private BigDecimal clerkageCharge;
    private BigDecimal hearingCharge;
    private BigDecimal draftingFee;
    private BigDecimal miscExpense;
    private BigDecimal others;
    private BigDecimal total;
       
    // getters and setters
}
