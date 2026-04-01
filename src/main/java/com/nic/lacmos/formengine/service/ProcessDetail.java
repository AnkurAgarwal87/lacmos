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
import com.nic.lacmos.formengine.RefDoc;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
"processDetailGuid",
"status",
"statusDate",
"sender",
"receiver",
"dataXml",
"dataJson",
"dataDoc",
"refDocs"
})
public class ProcessDetail {

@JsonProperty("processDetailGuid")
private String processDetailGuid;
@JsonProperty("status")
private String status;
@JsonProperty("statusDate")
private String statusDate;
@JsonProperty("sender")
private String sender;
@JsonProperty("receiver")
private String receiver;
@JsonProperty("dataXml")
private String dataXml;
@JsonProperty("dataJson")
private String dataJson;
@JsonProperty("dataDoc")
private String dataDoc;
@JsonProperty("refDocs")
private List<RefDoc> refDocs = null;
@JsonIgnore
private Map<String, Object> additionalProperties = new HashMap<String, Object>();

@JsonProperty("processDetailGuid")
public String getProcessDetailGuid() {
return processDetailGuid;
}

@JsonProperty("processDetailGuid")
public void setProcessDetailGuid(String processDetailGuid) {
this.processDetailGuid = processDetailGuid;
}

@JsonProperty("status")
public String getStatus() {
return status;
}

@JsonProperty("status")
public void setStatus(String status) {
this.status = status;
}

@JsonProperty("statusDate")
public String getStatusDate() {
return statusDate;
}

@JsonProperty("statusDate")
public void setStatusDate(String statusDate) {
this.statusDate = statusDate;
}

@JsonProperty("sender")
public String getSender() {
return sender;
}

@JsonProperty("sender")
public void setSender(String sender) {
this.sender = sender;
}

@JsonProperty("receiver")
public String getReceiver() {
return receiver;
}

@JsonProperty("receiver")
public void setReceiver(String receiver) {
this.receiver = receiver;
}

@JsonProperty("dataXml")
public String getDataXml() {
return dataXml;
}

@JsonProperty("dataXml")
public void setDataXml(String dataXml) {
this.dataXml = dataXml;
}

@JsonProperty("dataJson")
public String getDataJson() {
return dataJson;
}

@JsonProperty("dataJson")
public void setDataJson(String dataJson) {
this.dataJson = dataJson;
}

@JsonProperty("dataDoc")
public String getDataDoc() {
return dataDoc;
}

@JsonProperty("dataDoc")
public void setDataDoc(String dataDoc) {
this.dataDoc = dataDoc;
}

@JsonProperty("refDocs")
public List<RefDoc> getRefDocs() {
return refDocs;
}

@JsonProperty("refDocs")
public void setRefDocs(List<RefDoc> refDocs) {
this.refDocs = refDocs;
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