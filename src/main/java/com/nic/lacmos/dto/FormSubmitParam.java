package com.nic.lacmos.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FormSubmitParam {

    private String serviceCode;
    private String processCode;

    @JsonProperty("formParam")
    private FormParam formParam;

    // ================= Inner Class =================

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class FormParam {

        private String formCode;
        private String formName;
        private String sectionCode;
        private String sectionName;
        private String data;
        private List<String> refDocs;
    }
}

