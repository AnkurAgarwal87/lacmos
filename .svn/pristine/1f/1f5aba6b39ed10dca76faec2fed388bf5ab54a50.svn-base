package com.nic.lacmos.formengine.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
"internalProcessNumber",
"internalProcessDate",
"status",
"processDetails"
})
public class InternalProcess {

@JsonProperty("internalProcessNumber")
private String internalProcessNumber;
@JsonProperty("internalProcessDate")
private String internalProcessDate;
@JsonProperty("status")
private String status;
@JsonProperty("processDetails")
private List<ProcessDetail> processDetails = null;
@JsonIgnore
private Map<String, Object> additionalProperties = new HashMap<String, Object>();

@JsonProperty("internalProcessNumber")
public String getInternalProcessNumber() {
return internalProcessNumber;
}

@JsonProperty("internalProcessNumber")
public void setInternalProcessNumber(String internalProcessNumber) {
this.internalProcessNumber = internalProcessNumber;
}

@JsonProperty("internalProcessDate")
public String getInternalProcessDate() {
return internalProcessDate;
}

@JsonProperty("internalProcessDate")
public void setInternalProcessDate(String internalProcessDate) {
this.internalProcessDate = internalProcessDate;
}

@JsonProperty("status")
public String getStatus() {
return status;
}

@JsonProperty("status")
public void setStatus(String status) {
this.status = status;
}

@JsonProperty("processDetails")
public List<ProcessDetail> getProcessDetails() {
return processDetails;
}

@JsonProperty("processDetails")
public void setProcessDetails(List<ProcessDetail> processDetails) {
this.processDetails = processDetails;
}

@JsonAnyGetter
public Map<String, Object> getAdditionalProperties() {
return this.additionalProperties;
}

@JsonAnySetter
public void setAdditionalProperty(String name, Object value) {
this.additionalProperties.put(name, value);
}

}