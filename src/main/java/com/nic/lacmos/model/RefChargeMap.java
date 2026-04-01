package com.nic.lacmos.model;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "ref_chargemap", schema = "lacmos")
public class RefChargeMap {

	@Id
    @Column(name = "ref_charge_id")
    private Long refChargeId;

    @Column(name = "ref_charge_guid")
    private UUID refChargeGuid;

    @Column(name = "advocate_type_guid")
    private UUID advocateTypeGuid;

    @Column(name = "court_type_guid")
    private UUID courtTypeGuid;

    @Column(name = "professional_fee")
    private BigDecimal professionalFee;

    @Column(name = "fee_per_addl_appearance")
    private BigDecimal feePerAddlAppearance;

    @Column(name = "clerkage")
    private BigDecimal clerkage;

    @Column(name = "conference_fees")
    private BigDecimal conferenceFees;

    @Column(name = "miscellaneous_expenses")
    private BigDecimal miscellaneousExpenses;

    @Column(name = "drafting_fee")
    private BigDecimal draftingFee;

    @Column(name = "others")
    private BigDecimal others;

    @Column(name = "max_hearing")
    private Integer maxHearing;
}
