package com.mweka.natwende.facade;

import com.mweka.natwende.base.vo.BaseVO;
import com.mweka.natwende.service.util.ServiceLocator;

import jakarta.inject.Inject;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public abstract class AbstractFacade<V extends BaseVO> {

	protected Log log = LogFactory.getLog(this.getClass().getName());

    @SuppressWarnings({ "rawtypes", "unused" })
	private final Class voClass;

    @Inject
    protected ServiceLocator serviceLocator;

    @SuppressWarnings("rawtypes")
	public AbstractFacade(Class voClass) {
        this.voClass = voClass;
    }

}
