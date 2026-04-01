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
"queryNumber",
"queryCode",
"queryName",
"dataXml",
"dataJson",
"queryDoc",
"queryDate",
"isQueryResponded",
"queryRefDocs"
})
public class Query {

	public Query() {}
	  public Query(String queryNumber, String dataJson, String dataXml) {
			this.queryNumber = queryNumber;
			this.dataXml = dataXml;
			this.dataJson = dataJson;
		}	
	
	
	
@JsonProperty("queryNumber")
private String queryNumber;
@JsonProperty("queryCode")
private String queryCode;
@JsonProperty("queryName")
private String queryName;
@JsonProperty("dataXml")
private String dataXml;
@JsonProperty("dataJson")
private String dataJson;
@JsonProperty("queryDoc")
private String queryDoc;
@JsonProperty("queryDate")
private String queryDate;
@JsonProperty("isQueryResponded")
private String isQueryResponded;
@JsonProperty("queryRefDocs")
private List<QueryRefDoc> queryRefDocs = null;
@JsonProperty("responseXml")
private String responseXml;

@JsonProperty("responseJson")
private String responseJson;

@JsonProperty("responseDoc")
private String responseDoc;

@JsonProperty("responseDate")
private String responseDate;

@JsonProperty("responseSubmission")
private String responseSubmission;

@JsonProperty("ResponseDocs")
private List<ResponseDocs> ResponseDocs = null;
@JsonIgnore
private Map<String, Object> additionalProperties = new HashMap<String, Object>();

@JsonProperty("queryNumber")
public String getQueryNumber() {
return queryNumber;
}

@JsonProperty("queryNumber")
public void setQueryNumber(String queryNumber) {
this.queryNumber = queryNumber;
}

@JsonProperty("queryCode")
public String getQueryCode() {
return queryCode;
}

@JsonProperty("queryCode")
public void setQueryCode(String queryCode) {
this.queryCode = queryCode;
}

@JsonProperty("queryName")
public String getQueryName() {
return queryName;
}

@JsonProperty("queryName")
public void setQueryName(String queryName) {
this.queryName = queryName;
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

@JsonProperty("queryDoc")
public String getQueryDoc() {
return queryDoc;
}

@JsonProperty("queryDoc")
public void setQueryDoc(String queryDoc) {
this.queryDoc = queryDoc;
}

@JsonProperty("queryDate")
public String getQueryDate() {
return queryDate;
}

@JsonProperty("queryDate")
public void setQueryDate(String queryDate) {
this.queryDate = queryDate;
}

@JsonProperty("isQueryResponded")
public String getIsQueryResponded() {
return isQueryResponded;
}

@JsonProperty("isQueryResponded")
public void setIsQueryResponded(String isQueryResponded) {
this.isQueryResponded = isQueryResponded;
}

@JsonProperty("queryRefDocs")
public List<QueryRefDoc> getQueryRefDocs() {
return queryRefDocs;
}

@JsonProperty("queryRefDocs")
public void setQueryRefDocs(List<QueryRefDoc> queryRefDocs) {
this.queryRefDocs = queryRefDocs;
}
@JsonProperty("responseXml")
public String getResponseXml() {
	return responseXml;
}
@JsonProperty("responseXml")
public void setResponseXml(String responseXml) {
	this.responseXml = responseXml;
}
@JsonProperty("responseJson")
public String getResponseJson() {
	return responseJson;
}
@JsonProperty("responseJson")
public void setResponseJson(String responseJson) {
	this.responseJson = responseJson;
}
@JsonProperty("responseDoc")
public String getResponseDoc() {
	return responseDoc;
}
@JsonProperty("responseDoc")
public void setResponseDoc(String responseDoc) {
	this.responseDoc = responseDoc;
}
@JsonProperty("responseDate")
public String getResponseDate() {
	return responseDate;
}
@JsonProperty("responseDate")
public void setResponseDate(String responseDate) {
	this.responseDate = responseDate;
}
@JsonProperty("responseSubmission")
public String getResponseSubmission() {
	return responseSubmission;
}
@JsonProperty("responseSubmission")
public void setResponseSubmission(String responseSubmission) {
	this.responseSubmission = responseSubmission;
}

public List<ResponseDocs> getResponseDocs() {
	return ResponseDocs;
}
public void setResponseDocs(List<ResponseDocs> responseDocs) {
	ResponseDocs = responseDocs;
}
//@JsonProperty("queryResponseDoc")
//public List<QueryResponseDoc> getQueryResponseDoc() {
//	return queryResponseDoc;
//}
//@JsonProperty("queryResponseDoc")
//public void setQueryResponseDoc(List<QueryResponseDoc> queryResponseDoc) {
//	this.queryResponseDoc = queryResponseDoc;
//}
@JsonAnyGetter
public Map<String, Object> getAdditionalProperties() {
return this.additionalProperties;
}

@JsonAnySetter
public void setAdditionalProperty(String name, Object value) {
this.additionalProperties.put(name, value);
}

}