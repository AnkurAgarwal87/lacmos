package com.nic.lacmos.formengine.service;


import java.util.List;
//import com.app.mcd.preamble.dto.RefDocsFe;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "statusStageNo",
    "status",
    "actionDate",
    "sentToStage",
    "sentByStage",
    "sender",
    "receiver",
    "haveTransitStatus",
    "remark",
    "systemActioned",
    "queries",
    "templates",
    "internalProcesses",
    "dataJson",
    "refDocs"
})

public class FormEngineResponseModel {

    @JsonProperty("statusStageNo")
    private Integer statusStageNo;
    @JsonProperty("status")
    private String status;
    @JsonProperty("actionDate")
    private String actionDate;
    @JsonProperty("sentToStage")
    private String sentToStage;
    @JsonProperty("sentByStage")
    private String sentByStage;   
    @JsonProperty("sender")
    private String sender;
    @JsonProperty("receiver")
    private String receiver;
    @JsonProperty("haveTransitStatus")
    private Boolean haveTransitStatus;
    @JsonProperty("queries")
    private List<Query> queries;
    @JsonProperty("templates")
    private List<Template> templates;
    @JsonProperty("internalProcesses")
    private List<InternalProcess> internalProcesses;
    
    @JsonProperty("remark")
    private String remark;
    @JsonProperty("systemActioned")
    private String systemActioned;
    
    @JsonProperty("dataJson")
    private String dataJson;
    
    /*@JsonProperty("refDocs")
    private List<RefDocsFe> refDocs;*/

    
    
    
    @JsonProperty("sentByStage")
    public String getSentByStage() {
        return sentByStage;
    }

    @JsonProperty("sentByStage")
    public void setSentByStage(String sentByStage) {
        this.sentByStage = sentByStage;
    }
    
    
    
    /*public List<RefDocsFe> getRefDocs() {
		return refDocs;
	}

	public void setRefDocs(List<RefDocsFe> refDocs) {
		this.refDocs = refDocs;
	}*/

	@JsonProperty("sentToStage")
    public String getSentToStage() {
        return sentToStage;
    }

    @JsonProperty("sentToStage")
    public void setSentToStage(String sentToStage) {
        this.sentToStage = sentToStage;
    }
    
    @JsonProperty("statusStageNo")
    public Integer getStatusStageNo() {
        return statusStageNo;
    }

    @JsonProperty("statusStageNo")
    public void setStatusStageNo(Integer statusStageNo) {
        this.statusStageNo = statusStageNo;
    }

    @JsonProperty("status")
    public String getStatus() {
        return status;
    }

    @JsonProperty("status")
    public void setStatus(String status) {
        this.status = status;
    }

    @JsonProperty("actionDate")
    public String getActionDate() {
        return actionDate;
    }

    @JsonProperty("actionDate")
    public void setActionDate(String actionDate) {
        this.actionDate = actionDate;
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

    @JsonProperty("haveTransitStatus")
    public Boolean getHaveTransitStatus() {
        return haveTransitStatus;
    }

    @JsonProperty("haveTransitStatus")
    public void setHaveTransitStatus(Boolean haveTransitStatus) {
        this.haveTransitStatus = haveTransitStatus;
    }

    @JsonProperty("queries")
    public List<Query> getQueries() {
        return queries;
    }

    @JsonProperty("queries")
    public void setQueries(List<Query> queries) {
        this.queries = queries;
    }


    @JsonProperty("templates")
    public List<Template> getTemplates() {
		return templates;
	}
    @JsonProperty("templates")
	public void setTemplates(List<Template> templates) {
		this.templates = templates;
	}

	@JsonProperty("internalProcesses")
	public List<InternalProcess> getInternalProcesses() {
		return internalProcesses;
	}

    @JsonProperty("internalProcesses")
	public void setInternalProcesses(List<InternalProcess> internalProcesses) {
		this.internalProcesses = internalProcesses;
	}

    @JsonProperty("remark")
	public String getRemark() {
		return remark;
	}
    
    @JsonProperty("systemActioned")
	public String getSystemActioned() {
		return systemActioned;
	}
	
	@JsonProperty("remark")
	public void setRemark(String remark) {
		this.remark = remark;
	}

	@JsonProperty("systemActioned")
	public void setSystemActioned(String systemActioned) {
		this.systemActioned = systemActioned;
	}

	@JsonProperty("dataJson")
	public String getDataJson() {
		return dataJson;
	}

	@JsonProperty("dataJson")
	public void setDataJson(String dataJson) {
		this.dataJson = dataJson;
	}
 



}
