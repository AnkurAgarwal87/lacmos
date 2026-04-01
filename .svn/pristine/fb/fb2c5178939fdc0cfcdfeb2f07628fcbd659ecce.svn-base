package com.nic.lacmos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.nic.lacmos.model.MstCaseType;
import com.nic.lacmos.service.MstCaseTypeService;

import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/case-types")
public class MstCaseTypeController {

	@Autowired
    private MstCaseTypeService service;

    
    @GetMapping("/getAllCaseTypes")
    public List<MstCaseType> getAll() {
        return service.getAllCaseTypes();
    }

    @GetMapping("/active")
    public List<MstCaseType> getActive() {
        return service.getActiveCaseTypes();
    }

    @GetMapping("/{guid}")
    public MstCaseType getByGuid(@PathVariable UUID guid) {
        return service.getByGuid(guid);
    }
}