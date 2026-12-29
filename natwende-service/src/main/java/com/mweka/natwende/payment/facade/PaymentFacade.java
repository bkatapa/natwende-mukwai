package com.mweka.natwende.payment.facade;

import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import jakarta.xml.bind.JAXBElement;

import com.mweka.natwende.facade.AbstractFacade;
import com.mweka.natwende.payment.vo.PaymentList;
import com.mweka.natwende.payment.vo.PaymentVO;
import com.mweka.natwende.types.PaymentStatus;

@ApplicationScoped
@Transactional

@Path("/")
public class PaymentFacade  extends AbstractFacade<PaymentVO> {
	
	public PaymentFacade() {
		super(PaymentVO.class);
	}
	
	public PaymentVO savePayment(PaymentVO payment) throws Exception {
		try {
			return serviceLocator.getPaymentDataFacade().update(payment);
		}
		catch (Exception ex) {
			log.debug(ex);
			throw new RuntimeException(ex);
		}
	}
	
	public PaymentVO obtainByRef(PaymentVO payment) {
		return serviceLocator.getPaymentDataFacade().getByRef(payment.getRef());
	}
	
	@GET
	@Path("all/phone/{phoneNumber}/{paymentStatus}")
	@Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	public Response getPaymentList(@PathParam("phoneNumber") String phoneNumber, @PathParam("paymentStatus") String paymentStatusString) {
		List<String> possibleValues = new ArrayList<>();
		for (PaymentStatus p : PaymentStatus.values()) {
			possibleValues.add(p.getDisplay().toLowerCase());
		}
		if (possibleValues.contains(paymentStatusString)) {
			PaymentStatus paymentStatus = PaymentStatus.valueOf(paymentStatusString.toUpperCase());
			List<PaymentVO> resultList = serviceLocator.getPaymentDataFacade().getPaymentListByPhoneAndStatus(phoneNumber, paymentStatus);
			return Response.status(Status.OK)
					.entity(new PaymentList(resultList))
					.build();
		}
		return  Response.status(Status.EXPECTATION_FAILED)
				.entity("Unexpected payment status" + paymentStatusString)
				.build();
	}
	
	@PUT
	@Path("one/phone")
	@Consumes({MediaType.APPLICATION_XML})
	@Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	public Response updatePaymentStatus(JAXBElement<PaymentVO> p) {
		PaymentVO payment = p.getValue();
		String successMsg = "Payment with ref [" + payment.getRef() + "] updated successfully.";
		try {
			serviceLocator.getPaymentDataFacade().update(payment);
			log.debug(successMsg);
		}
		catch (Exception ex) {
			log.debug(ex);
			return  Response.status(Status.EXPECTATION_FAILED)
					.entity("Unexpected outcome to payment status update: " + ex)
					.build();
		}
		return  Response.status(Status.OK)
				.entity(successMsg)
				.build();
	}
	
}
