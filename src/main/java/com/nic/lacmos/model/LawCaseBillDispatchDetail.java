package com.nic.lacmos.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sec_law_case_dispatch_detail")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LawCaseBillDispatchDetail {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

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

	@Column(length = 150)
	private String address;

	private LocalDateTime createdAt;
}
