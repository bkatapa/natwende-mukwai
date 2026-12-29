package com.mweka.natwende.converter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Named;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.mweka.natwende.user.vo.RoleVO;
import com.mweka.natwende.service.util.ServiceLocator;

@Named("RoleVOConverter")
@FacesConverter(forClass = RoleVO.class)
@ApplicationScoped
public class RoleVOConveter implements Converter {
	private Log log = LogFactory.getLog(this.getClass());

	@Inject
	public ServiceLocator serviceLocator;

	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		if (StringUtils.isBlank(value)) {
			return new RoleVO();
		}
		Long id = NumberUtils.toLong(value, -2L);
		try {
			return serviceLocator.getRoleDataFacade().getById(id);
		} catch (Exception ex) {
			log.debug(ex);
		}
		return new RoleVO();
	}

	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value) {
		if (value == null || !(value instanceof RoleVO)) {
			return "";
		}
		if (value instanceof String && "ALL".equalsIgnoreCase((String) value)) {
			return "";
		}
		RoleVO vo = (RoleVO) value;
		return String.valueOf(vo.getId());
	}
}
