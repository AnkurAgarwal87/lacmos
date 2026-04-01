package com.nic.lacmos.formengine;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiFEResponse {
    private boolean success;
    private String message;
    private String data;   // <-- Base64 STRING
}
