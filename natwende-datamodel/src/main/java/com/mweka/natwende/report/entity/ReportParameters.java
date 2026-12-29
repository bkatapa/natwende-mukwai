package com.mweka.natwende.report.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.mweka.natwende.base.BaseEntity;

@Entity
@Table(name="report_parameters")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ReportParameters.findAll", query="SELECT rp FROM ReportParameters rp"),
    @NamedQuery(name = "ReportParameters.findByReportId", query ="SELECT rp FROM ReportParameters rp where rp.report.id = :reportId order by rp.displayOrder")
})
public class ReportParameters extends BaseEntity {
	private static final long serialVersionUID = 1L;
	
	@ManyToOne
	@JoinColumn(name = "report_id")
	private Report report;	
	
	@NotNull 
	private String paramkey;
	
	@NotNull 
	private String paramvalue;
	
	private String paramType;	
	private Integer displayOrder;
	
	public Report getReport() {
		return report;
	}
	public void setReport(Report report) {
		this.report = report;
	}
	public String getParamkey() {
		return paramkey;
	}
	public void setParamkey(String paramkey) {
		this.paramkey = paramkey;
	}
	public String getParamvalue() {
		return paramvalue;
	}
	public void setParamvalue(String paramvalue) {
		this.paramvalue = paramvalue;
	}
	
	public String getParamType() {
		return paramType;
	}
	
	public void setParamType(String value) {
		paramType = value;
	}
	public Integer getDisplayOrder() {
		return displayOrder;
	}
	public void setDisplayOrder(Integer displayOrder) {
		this.displayOrder = displayOrder;
	}
	

}
