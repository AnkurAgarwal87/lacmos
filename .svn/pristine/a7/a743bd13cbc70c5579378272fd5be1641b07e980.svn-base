package com.nic.lacmos.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nic.lacmos.model.AdvocateDetail;
import com.nic.lacmos.service.AdvocateDetailService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/advocates")
public class AdvocateDetailController {

    @Autowired
    private AdvocateDetailService service;

    @GetMapping("/names")
    public List<String> getAdvocateNames(@RequestHeader("Authorization") String token) {
        return service.getAllAdvocateNames(token);
    }
    
    /*@GetMapping("/{guid}/name")
    public String getAdvocateName(@PathVariable UUID guid) {
        return service.getAdvocateNameByGuid(guid);
    }*/
    
    @GetMapping("/getAllAdvocates")
    public List<AdvocateDetail> getAllAdvocates() {
        return service.getAllAdvocateDetails();
    }
    
    @GetMapping("/{advocateTypeGuid}")
    public ResponseEntity<List<AdvocateDetail>> getByAdvocateType(
            @PathVariable UUID advocateTypeGuid,@RequestHeader("Authorization") String token) {

        List<AdvocateDetail> list =
        		service.getAdvocatesByType(advocateTypeGuid, token.substring(7));

        return ResponseEntity.ok(list);
    }
}
