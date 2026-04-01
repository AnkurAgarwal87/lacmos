package com.nic.lacmos.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nic.lacmos.model.MstCourt;
import com.nic.lacmos.model.MstCourtType;
import com.nic.lacmos.repository.MstCourtRepository;
import com.nic.lacmos.repository.MstCourtTypeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MstCourtServiceImpl implements MstCourtService {

	@Autowired
    private MstCourtRepository mstCourtRepository;
	@Autowired
    private MstCourtTypeRepository mstCourtTypeRepository;

    /*@Override
    public List<MstCourt> getCourtsByCourtTypeGuid(UUID courtTypeGuid) {

        MstCourtType courtType = mstCourtTypeRepository.findById(courtTypeGuid)
                .orElseThrow(() -> new RuntimeException("Court Type not found"));

        return mstCourtRepository.findByCourtType(courtType);
    }*/

	@Override
	public List<MstCourt> getAllCourts() {
		return mstCourtRepository.findAll();
	}
}