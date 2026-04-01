package com.nic.lacmos.formengine;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
//"docGuid",
"id"	,
"docCode",
"docDesc",
"docNameExt",
"doc"
//"docName"
})
public class RefDoc {

//@JsonProperty("docGuid")
//private String docGuid;
	
@JsonProperty("docCode")
private String docCode;
@JsonProperty("docDesc")
private String docDesc;
@JsonProperty("doc")
private String doc;
@JsonProperty("docNameExt")
private String docNameExt;


/*
@JsonProperty("docName")
private String docName;
*/

@JsonProperty("id")
private String id;

/*
@JsonIgnore
private Map<String, Object> additionalProperties = new HashMap<String, Object>();


@JsonProperty("docGuid")
public String getDocGuid() {
return docGuid;
}

@JsonProperty("docGuid")
public void setDocGuid(String docGuid) {
this.docGuid = docGuid;
}
*/
@JsonProperty("docCode")
public String getDocCode() {
return docCode;
}

@JsonProperty("docCode")
public void setDocCode(String docCode) {
this.docCode = docCode;
}

@JsonProperty("docDesc")
public String getDocDesc() {
return docDesc;
}

@JsonProperty("docDesc")
public void setDocDesc(String docDesc) {
this.docDesc = docDesc;
}


@JsonProperty("docNameExt")
public String getDocNameExt() {
	return docNameExt;
}
@JsonProperty("docNameExt")
public void setDocNameExt(String docNameExt) {
	this.docNameExt = docNameExt;
}

@JsonProperty("doc")
public String getDoc() {
return doc;
}

@JsonProperty("doc")
public void setDoc(String doc) {
this.doc = doc;
}

/*
@JsonAnyGetter
public Map<String, Object> getAdditionalProperties() {
return this.additionalProperties;
}

@JsonAnySetter
public void setAdditionalProperty(String name, Object value) {
this.additionalProperties.put(name, value);
}
*/
/*@JsonProperty("docName")
public String getDocName() {
	return docName;
}*/
public String getid() {
	return id;
}

public void setid(String id) {
	this.id = id;
}
/*
@JsonProperty("docName")
public void setDocName(String docName) {
	this.docName = docName;
}
*/
}