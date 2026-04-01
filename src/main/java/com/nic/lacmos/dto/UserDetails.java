package com.nic.lacmos.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserDetails {

	 private String userProfileGuid;
	 private String userGuid;
	 private String authTypeCode;
	 private String userSystemCode;
	 private String userSpecifiedCode;
	 private String loginId;
	 private String emailId;
	 private String mobileNumber;
	 private String userTypeCode;
     private String roleCode;
    
}
