package com.nic.lacmos.repository;

import java.math.BigDecimal;
import java.util.UUID;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nic.lacmos.dto.BillSummaryResponse;

@Repository
public class BillRepository {

	@PersistenceContext
    private EntityManager entityManager;

    public BillSummaryResponse calculateBillSummary(
            UUID courtGuid,
            UUID advocateGuid,
            Integer hearing) {

        Query query = entityManager.createNativeQuery(
                "SELECT * FROM lacmos.calculate_bill_summary(:courtGuid, :advocateGuid, :hearing)");

        query.setParameter("courtGuid", courtGuid);
        query.setParameter("advocateGuid", advocateGuid);
        query.setParameter("hearing", hearing);

        Object[] result = (Object[]) query.getSingleResult();

        BillSummaryResponse response = new BillSummaryResponse();

        response.setProfessionalFee((BigDecimal) result[0]);
        response.setClerkageCharge((BigDecimal) result[1]);
        response.setHearingCharge((BigDecimal) result[2]);
        //response.setAdditionalHearingCharge((BigDecimal) result[3]);
        response.setDraftingFee((BigDecimal) result[4]);
        response.setMiscExpense((BigDecimal) result[5]);
        response.setTotal((BigDecimal) result[6]);

        return response;
    }
	
}
