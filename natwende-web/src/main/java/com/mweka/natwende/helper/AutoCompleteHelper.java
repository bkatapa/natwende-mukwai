package com.mweka.natwende.helper;

import jakarta.inject.Inject;
import jakarta.inject.Named;

import org.apache.commons.logging.Log;

import com.mweka.natwende.service.util.ServiceLocator;

@Named
public class AutoCompleteHelper {

	@Inject
	private ServiceLocator serviceLocator;

	@Inject
	private transient Log log;

}
