package com.nic.lacmos.dto;

import lombok.Data;

@Data
public class FetchDocumentResponseDTO {

	private String status;
	private String message;
	private String doc;
	private String contentType;
}
