package com.mweka.natwende.operator.facade;

import jakarta.transaction.Transactional;
import jakarta.inject.Inject;

import jakarta.enterprise.context.ApplicationScoped;

import org.apache.commons.logging.LogFactory;

import com.mweka.natwende.facade.AbstractFacade;
import com.mweka.natwende.operator.vo.OperatorSettingsVO;
import com.mweka.natwende.service.util.ServiceLocator;

@ApplicationScoped
@Transactional

public class OperatorSettingsFacade extends AbstractFacade<OperatorSettingsVO> {

    @Inject
    private ServiceLocator serviceLocator;

    public OperatorSettingsFacade() {
    	super(OperatorSettingsVO.class);
    	this.log = LogFactory.getLog(this.getClass().getName());
    }

}
