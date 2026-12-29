package com.mweka.natwende.service.util;

import java.util.Date;
import java.util.List;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;

import jakarta.inject.Inject;
import jakarta.enterprise.context.ApplicationScoped;

import com.mweka.natwende.trip.search.vo.TempBookingSearchVO;
import com.mweka.natwende.trip.vo.TempBookingVO;
import com.mweka.natwende.types.SeatStatus;
import com.mweka.natwende.service.util.ServiceLocator;
 
@ApplicationScoped
public class SeatUpdaterTimer {
 
    @Inject
    private ServiceLocator serviceLocator;
 
    public void execute() {
        TempBookingSearchVO searchVO = new TempBookingSearchVO();
        searchVO.setSeatStatus(SeatStatus.OCCUPIED);
        List<TempBookingVO> resultList = serviceLocator.getTempBookingDataFacade().findBySearchVO(searchVO);        
        
        for (TempBookingVO result : resultList) {
        	Date lastHeartBeat = result.getLastHeartBeat();
        	LocalDateTime dt1 = lastHeartBeat.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
    		LocalDateTime dt2 = LocalDateTime.now();
    		long minutes = ChronoUnit.MINUTES.between(dt1, dt2) % 60;
        	if (minutes >= 5) {
				result.setWsSessionId(null);				
				result.setLastHeartBeat(new Date());				
				result.setSeatStatus(SeatStatus.VACANT);
				serviceLocator.getTempBookingDataFacade().update(result);
			}
        }
    }
 
}
