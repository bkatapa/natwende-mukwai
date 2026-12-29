package com.mweka.natwende.resource.payment;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import jakarta.xml.bind.JAXBElement;

import com.mweka.natwende.payment.vo.PaymentEvent;
import com.mweka.natwende.payment.vo.PaymentList;
import com.mweka.natwende.payment.vo.PaymentVO;
import com.mweka.natwende.resource.AbstractResourceBean;
import com.mweka.natwende.trip.vo.ReservationVO;
import com.mweka.natwende.types.BookingStatus;
import com.mweka.natwende.types.PaymentStatus;

@Named
@Path("/payments")
public class PaymentResource extends AbstractResourceBean<PaymentVO> {
	/**
	 * 
	 */
	private static final long serialVersionUID = 3268777483232446445L;
	
	@Inject
	private Event<PaymentEvent> paymentEvent;

	@GET
	@Path("phone/{customerPhone}/{paymentStatus}")
	@Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	public Response getEntityList(@PathParam("customerPhone") String customerPhone,	@PathParam("paymentStatus") String paymentStatus) {
		List<String> possibleValues = new ArrayList<>();
		for (PaymentStatus p : PaymentStatus.values()) {
			possibleValues.add(p.getDisplay().toLowerCase());
		}
		if (!possibleValues.contains(paymentStatus.toLowerCase())) {
			return Response.status(Status.EXPECTATION_FAILED)
					.entity("Unexpected paymentStatus parameter: " + paymentStatus)
					.build();
		}
		PaymentStatus pStatus = PaymentStatus.valueOf(paymentStatus.toUpperCase());
		List<PaymentVO> resultList = serviceLocator.getPaymentDataFacade().getPaymentListByPhoneAndStatus(customerPhone, pStatus);
		return Response.status(Status.OK)
				.entity(new PaymentList(resultList))
				.build();
	}
	
	@POST
	@Path("create")
	@Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	@Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	public Response create(PaymentVO vo) {
		if (vo == null) {
			return Response.status(Status.EXPECTATION_FAILED)
					.entity("Unexpexted payment parameter: " + vo)
					.build();
		}
		log.debug("Payment received for persisting to database: " + vo.getRef());
		try {
			vo = serviceLocator.getPaymentDataFacade().update(vo);
		}
		catch (Exception ex) {
			return Response.status(Status.EXPECTATION_FAILED)
					.entity("Unexpexted payment persist outcome: " + ex)
					.build();
		}
		return Response.status(Status.OK)
				.entity(vo)
				.build(); 
	}
	
	@PUT
	@Path("ref")
	@Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	public Response updatePaymentStatus(JAXBElement<PaymentVO> p) {
		PaymentVO payment = p.getValue();
		try {
			PaymentVO result = serviceLocator.getPaymentDataFacade().getByRef(payment.getRef());
			result.setPaymentStatus(payment.getPaymentStatus());
			payment = serviceLocator.getPaymentDataFacade().update(result);
			ReservationVO reservation = serviceLocator.getReservationDataFacade().getByPaymentRef(payment.getRef());
			
			switch (payment.getPaymentStatus()) {
			case AUTHORIZED : reservation.setBookingStatus(BookingStatus.CONFIRMED);
			break;
			case DECLINED : reservation.setBookingStatus(BookingStatus.FAILED);
			break;
			default : reservation.setBookingStatus(BookingStatus.UNKNOWN);
			}
			serviceLocator.getReservationDataFacade().update(reservation);
			paymentEvent.fire(new PaymentEvent(payment));
			log.debug("Payment ref [" + payment.getRef() + "] updated successfully.");
		}
		catch (Exception ex) {
			log.debug(ex);
			return Response.status(Status.EXPECTATION_FAILED)
					.entity("Unexpected outcome on paymentStatus update: " + ex.getMessage())
					.build(); 
		}
		return Response.status(Status.OK)
				.entity("Payment with ref [" + payment.getRef() + "] updated successfully.")
				.build();
	}
	
	@DELETE
	@Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	@Produces({MediaType.TEXT_PLAIN})
	@Path("delete/{id}")
	public Response delete(@PathParam("id") Long id) {
		try {
			serviceLocator.getPaymentDataFacade().deleteById(id);
		}
		catch (Exception ex) {
			return Response.status(Status.EXPECTATION_FAILED)
					.entity("Unexpexted payment purge outcome. [id=" + id + "],\n" + ex)
					.build();
		}
		return Response.status(Status.OK)
				.entity("Payment successfully deleted. [id=" + id + "]")
				.build();
	}
}
