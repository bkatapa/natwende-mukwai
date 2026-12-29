package com.mweka.natwende.converter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Named;

import org.apache.commons.lang3.StringUtils;
//import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.mweka.natwende.route.vo.StopVO;
import com.mweka.natwende.service.util.ServiceLocator;

@Named("StopVOConverter")
@FacesConverter(forClass = StopVO.class)
@ApplicationScoped
public class StopVOConverter implements Converter {

	private Log log = LogFactory.getLog(this.getClass());

	@Inject
	public ServiceLocator serviceLocator;

	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		if (StringUtils.isBlank(value)) {
			return new StopVO();
		}
		Long id = Long.valueOf(value);// NumberUtils.toLong(value, -2L);
		// if (id == null || id == -2L) {
		// return new StopVO();
		// }
		try {
			return serviceLocator.getStopFacade().obtainStopById(id);
		} catch (Exception ex) {
			log.debug(ex);
		}
		return new StopVO();
	}

	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value) {
		if (value == null || !(value instanceof StopVO)) {
			return "";
		}
		if (value instanceof String && "ALL".equalsIgnoreCase((String) value)) {
			return "";
		}
		StopVO vo = (StopVO) value;
		return String.valueOf(vo.getId());
	}
}
