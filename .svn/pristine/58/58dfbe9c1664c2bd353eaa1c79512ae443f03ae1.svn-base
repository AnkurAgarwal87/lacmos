package com.nic.lacmos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.nic.lacmos.model.MstAdvocateType;
import com.nic.lacmos.service.MstAdvocateTypeService;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/advocate-types")
public class MstAdvocateTypeController {

    @Autowired
    private MstAdvocateTypeService service;

    @GetMapping("/getAllAdvTypes")
    public List<MstAdvocateType> getAllAdvocateTypes() {
        return service.findAll();
    }
}