package com.mweka.natwende.cdi;

import jakarta.enterprise.inject.Produces;

import com.mweka.natwende.util.StretchHelper;

public class StretchHelperInstanceProducer {

	@Produces
	@StretchHelperInstance
	public StretchHelper newInstance() {
		return new StretchHelper();
	}
}
