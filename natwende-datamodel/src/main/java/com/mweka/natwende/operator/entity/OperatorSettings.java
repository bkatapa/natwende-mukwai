package com.mweka.natwende.operator.entity;

import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.mweka.natwende.base.BaseEntity;
import com.mweka.natwende.types.ConfigAttribute;

@Entity
@Table(name="OperatorSettings")
public class OperatorSettings extends BaseEntity {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@NotNull
	@Size(min = 1)
	private String name;
	@ElementCollection
	@CollectionTable(name="ConfigAttributes")
	private List<ConfigAttribute> configAttributes;
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public List<ConfigAttribute> getConfigAttributes() {
		return configAttributes;
	}
	
	public void setConfigAttributes(List<ConfigAttribute> configAttributes) {
		this.configAttributes = configAttributes;
	}	
}
