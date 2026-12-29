package com.mweka.natwende.trip.facade;

import jakarta.transaction.Transactional;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

import com.mweka.natwende.facade.AbstractFacade;
import com.mweka.natwende.trip.vo.BookingVO;

@ApplicationScoped
@Transactional

public class BookingFacade extends AbstractFacade<BookingVO> {

	public BookingFacade() {
		super(BookingVO.class);
	}

	public void deleteBooking(Long bookingId) throws Exception {
		try {
			serviceLocator.getBookingDataFacade().deleteById(bookingId);
		}
		catch (Exception ex) {
			log.debug(ex);
			throw new RuntimeException(ex);
		}
	}
	
	public List<BookingVO> obtainListByTripId(Long tripId) throws Exception {
		try {
			return serviceLocator.getBookingDataFacade().getListByTripId(tripId);
		}
		catch (Exception ex) {
			log.debug(ex);
			throw new RuntimeException(ex);
		}
	}
}
