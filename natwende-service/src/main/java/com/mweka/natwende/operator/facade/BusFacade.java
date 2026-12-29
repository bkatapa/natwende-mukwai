package com.mweka.natwende.operator.facade;

import jakarta.transaction.Transactional;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import com.mweka.natwende.facade.AbstractFacade;
import com.mweka.natwende.operator.vo.BusVO;
import com.mweka.natwende.operator.vo.OperatorVO;
import com.mweka.natwende.types.Status;

@ApplicationScoped
@Transactional

public class BusFacade extends AbstractFacade<BusVO> {

	public BusFacade() {
		super(BusVO.class);
	}
	
	public void saveBus(BusVO bus) throws Exception {
		try {
			serviceLocator.getBusDataFacade().update(bus);
		}
		catch (Exception ex) {
			log.debug(ex);
			throw new RuntimeException(ex);
		}
	}

	public void deleteBus(Long busId) throws Exception {
		try {
			serviceLocator.getBusDataFacade().deleteById(busId);
		}
		catch (Exception ex) {
			log.debug(ex);
			throw new RuntimeException(ex);
		}
	}
	
	public List<BusVO> obtainBusListByOperatorAndStatus(Long operatorId, Status status) throws Exception {
		try {
			return serviceLocator.getBusDataFacade().getAllByOperatorIdAndStatus(operatorId, status);
		}
		catch (Exception ex) {
			log.debug(ex);
			throw new RuntimeException(ex);
		}
	}
	
	public List<BusVO> getByOperator(OperatorVO operator) throws Exception {
		return serviceLocator.getBusDataFacade().getAllByOperatorIdAndStatus(operator.getId(), Status.ACTIVE);
	}
	
	public List<BusVO> getUnScheduled(OperatorVO operator) {
		List<BusVO> resultList = serviceLocator.getBusDataFacade().getUnScheduled(operator.getId());
		return resultList;
	}
	
}
