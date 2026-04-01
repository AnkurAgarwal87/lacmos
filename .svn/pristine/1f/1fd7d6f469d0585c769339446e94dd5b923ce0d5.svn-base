package com.nic.lacmos.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nic.lacmos.dto.LawCaseBillDispatchRequestDTO;
import com.nic.lacmos.model.LawCaseBillDispatchDetail;
import com.nic.lacmos.repository.LawCaseBillDispatchRepository;

@Service
public class LawCaseBillDispatchService {

	@Autowired
	private LawCaseBillDispatchRepository repository;

    public LawCaseBillDispatchDetail save(LawCaseBillDispatchRequestDTO request) {

        LawCaseBillDispatchDetail entity =
                LawCaseBillDispatchDetail.builder()
                        .billSubmissionDate(request.getBillSubmissionDate())
                        .hearingDate(request.getHearingDate())
                        .caseStartDate(request.getCaseStartDate())
                        .disposedDate(request.getDisposedDate())
                        .hearingCount(request.getHearingCount())
                        .partBill(request.getPartBill())
                        .professionalFee(request.getProfessionalFee())
                        .clerkage(request.getClerkage())
                        .perHearing(request.getPerHearing())
                        .draftingFee(request.getDraftingFee())
                        .miscExpenses(request.getMiscExpenses())
                        .total(request.getTotal())
                        .pan(request.getPan())
                        .accountNo(request.getAccountNo())
                        .bankName(request.getBankName())
                        .rtgsNeftCode(request.getRtgsNeftCode())
                        .address(request.getAddress())
                        .createdAt(LocalDateTime.now())
                        .build();

        return repository.save(entity);
    }
	
}
