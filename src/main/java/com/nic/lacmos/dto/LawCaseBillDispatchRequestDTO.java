package com.nic.lacmos.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LawCaseBillDispatchRequestDTO {

	private LocalDate billSubmissionDate;
    private LocalDate hearingDate;
    private LocalDate caseStartDate;
    private LocalDate disposedDate;

    private Integer hearingCount;
    private String partBill;

    private BigDecimal professionalFee;
    private BigDecimal clerkage;
    private BigDecimal perHearing;
    private BigDecimal draftingFee;
    private BigDecimal miscExpenses;
    private BigDecimal total;

    private String pan;
    private String accountNo;
    private String bankName;
    private String rtgsNeftCode;
    private String address;
}
