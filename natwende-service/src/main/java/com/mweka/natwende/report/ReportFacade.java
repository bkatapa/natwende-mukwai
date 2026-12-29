package com.mweka.natwende.report;

import jakarta.transaction.Transactional;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import jakarta.inject.Inject;

import jakarta.enterprise.context.ApplicationScoped;

import com.mweka.natwende.report.vo.ReportVO;
import com.mweka.natwende.service.util.SystemConfigurationBean;

@ApplicationScoped
@Transactional

public class ReportFacade  {

	
	@Inject
	SystemConfigurationBean systemConfigurationBean;
	
	public void generateBookingVoucher(Integer bookingId, OutputStream os) throws Exception {
		
	}

	public void generateReport(ReportVO reportVO, ByteArrayOutputStream os) throws IOException, Exception {
		
	}
	

}
