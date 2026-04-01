package com.nic.lacmos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.nic.lacmos.model.MstCourt;
import com.nic.lacmos.model.MstCourtType;
import com.nic.lacmos.service.MstCourtService;
import com.nic.lacmos.service.MstCourtTypeService;

import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/court")
public class MstCourtTypeController {

    @Autowired
    private MstCourtTypeService service;
    @Autowired
    private MstCourtService mstCourtService;

    @GetMapping
    public List<MstCourtType> getAllCourtTypes() {
        return service.findAll();
    }
    
    /*@GetMapping("/by-court-type/{courtTypeGuid}")
    public ResponseEntity<List<MstCourt>> getCourtsByCourtType(
            @PathVariable UUID courtTypeGuid) {

        return ResponseEntity.ok(
                mstCourtService.getCourtsByCourtTypeGuid(courtTypeGuid)
        );
    }*/
    
    @GetMapping("getAllCourts")
    public List<MstCourt> getAllCourts() {
        return mstCourtService.getAllCourts();
    }
    
}