package com.nic.lacmos.dto;

import java.time.OffsetDateTime;

import lombok.Data;

@Data
public class BillDetailsDTO {

	private OffsetDateTime billSubmissionDate;
    private OffsetDateTime hearingDate;
    private OffsetDateTime caseStartDate;
    private OffsetDateTime disposedDate;

    private String hearingCount;
    private String partBill;
}
