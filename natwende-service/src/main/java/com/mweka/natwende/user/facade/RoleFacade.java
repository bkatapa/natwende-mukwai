package com.mweka.natwende.user.facade;

import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

import jakarta.inject.Inject;

import jakarta.enterprise.context.ApplicationScoped;

import org.apache.commons.logging.LogFactory;

import com.mweka.natwende.exceptions.RoleNotFoundException;
import com.mweka.natwende.facade.AbstractFacade;
import com.mweka.natwende.types.RoleType;
import com.mweka.natwende.user.vo.RoleVO;
import com.mweka.natwende.user.vo.UserRoleLinkVO;
import com.mweka.natwende.service.util.ServiceLocator;

@ApplicationScoped
@Transactional

public class RoleFacade extends AbstractFacade<RoleVO> {

    @Inject
    ServiceLocator serviceLocator;

    public RoleFacade() {
        super(RoleVO.class);
        this.log = LogFactory.getLog(this.getClass().getName());
    }
    
    public List<RoleVO> getDatabaseRoleVOsByRoleTypes(List<RoleType> roleTypes) {
    	List<RoleVO> roleVOs = new ArrayList<RoleVO>();
    	for (RoleType roleType : roleTypes) {
    		try {
				roleVOs.add(serviceLocator.getRoleDataFacade().getRolebyRoleType(roleType));
			} catch (RoleNotFoundException e) {
				log.debug(e);
				throw new RuntimeException(e);
			}
    	}
    	return roleVOs;
    }
    
    public List<RoleVO> getDatabaseRoleVOsByUserId(long userId) {
    	List<UserRoleLinkVO> linkVOs = serviceLocator.getUserRoleLinkDataFacade().getUserRoleLinksByUserId(userId);
    	List<RoleVO> roleVOs = new ArrayList<RoleVO>();
    	for (UserRoleLinkVO linkVO : linkVOs) {
    		roleVOs.add(linkVO.getRole());
    	}
    	return roleVOs;
    }

}
