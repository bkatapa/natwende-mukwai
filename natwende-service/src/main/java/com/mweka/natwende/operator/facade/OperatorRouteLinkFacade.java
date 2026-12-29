package com.mweka.natwende.operator.facade;

import jakarta.transaction.Transactional;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import com.mweka.natwende.facade.AbstractFacade;
import com.mweka.natwende.operator.vo.OperatorRouteLinkVO;
import com.mweka.natwende.operator.vo.SeatVO;

@ApplicationScoped
@Transactional

public class OperatorRouteLinkFacade extends AbstractFacade<SeatVO> {

	public OperatorRouteLinkFacade() {
		super(OperatorRouteLinkVO.class);
	}

	public void deleteOperatorRouteLink(Long linkId) throws Exception {
		try {
			serviceLocator.getOperatorRouteLinkDataFacade().deleteById(linkId);
		} catch (Exception ex) {
			log.debug(ex);
			throw new RuntimeException(ex);
		}
	}

	public List<OperatorRouteLinkVO> obtainListByOperatorId(Long operatorId) throws Exception {
		try {
			return serviceLocator.getOperatorRouteLinkDataFacade().getListByOperatorId(operatorId);
		} catch (Exception ex) {
			log.debug(ex);
			throw new RuntimeException(ex);
		}
	}
	
	public OperatorRouteLinkVO fetchByOperatorIdAndRouteId(Long operatorId, Long routeId) throws Exception {
		OperatorRouteLinkVO result = serviceLocator.getOperatorRouteLinkDataFacade().getByOperatorIdAndRouteId(operatorId, routeId);
		return result;
	}

}
