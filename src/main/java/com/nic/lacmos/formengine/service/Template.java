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
"templateId",
"templateGuid",
"templateCode",
"templateName",
"dataXml",
"dataJson",
"templateDoc",
"templateDate",
"templateRefDocs"
})
public class Template {

@JsonProperty("templateId")
private String templateId;
@JsonProperty("templateGuid")
private String templateGuid;
@JsonProperty("templateCode")
private String templateCode;
@JsonProperty("templateName")
private String templateName;
@JsonProperty("dataXml")
private String dataXml;
@JsonProperty("dataJson")
private String dataJson;
@JsonProperty("templateDoc")
private String templateDoc;
@JsonProperty("templateDate")
private String templateDate;
@JsonProperty("templateRefDocs")
private List<TemplateRefDoc> templateRefDocs = null;
@JsonIgnore
private Map<String, Object> additionalProperties = new HashMap<String, Object>();

@JsonProperty("templateId")
public String getTemplateId() {
return templateId;
}

@JsonProperty("templateId")
public void setTemplateId(String templateId) {
this.templateId = templateId;
}

@JsonProperty("templateGuid")
public String getTemplateGuid() {
return templateGuid;
}

@JsonProperty("templateGuid")
public void setTemplateGuid(String templateGuid) {
this.templateGuid = templateGuid;
}

@JsonProperty("templateCode")
public String getTemplateCode() {
return templateCode;
}

@JsonProperty("templateCode")
public void setTemplateCode(String templateCode) {
this.templateCode = templateCode;
}

@JsonProperty("templateName")
public String getTemplateName() {
return templateName;
}

@JsonProperty("templateName")
public void setTemplateName(String templateName) {
this.templateName = templateName;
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

@JsonProperty("templateDoc")
public String getTemplateDoc() {
return templateDoc;
}

@JsonProperty("templateDoc")
public void setTemplateDoc(String templateDoc) {
this.templateDoc = templateDoc;
}

@JsonProperty("templateDate")
public String getTemplateDate() {
return templateDate;
}

@JsonProperty("templateDate")
public void setTemplateDate(String templateDate) {
this.templateDate = templateDate;
}

@JsonProperty("templateRefDocs")
public List<TemplateRefDoc> getTemplateRefDocs() {
return templateRefDocs;
}

@JsonProperty("templateRefDocs")
public void setTemplateRefDocs(List<TemplateRefDoc> templateRefDocs) {
this.templateRefDocs = templateRefDocs;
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