package com.mweka.natwende.converter;

import jakarta.faces.convert.EnumConverter;
import jakarta.faces.convert.FacesConverter;

import com.mweka.natwende.types.RoleType;

@FacesConverter(value="SecurityRoleConverter")
public class SecurityRoleConverter extends EnumConverter {

    public SecurityRoleConverter() {
        super(RoleType.class);
    }

}
