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

import com.mweka.natwende.operator.vo.BusVO;
import com.mweka.natwende.service.util.ServiceLocator;

@Named("BusVOConverter")
@FacesConverter(forClass = BusVO.class)
@ApplicationScoped
public class BusVOConverter implements Converter {
	
	private Log log = LogFactory.getLog(this.getClass());

    @Inject
    public ServiceLocator serviceLocator;

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
    	if (StringUtils.isEmpty(value)) {
    		return new BusVO();
    	}
    	Long id = NumberUtils.toLong(value, -2L);
        if (id == null || id == -2L) {
            return new BusVO();
        }        
        try {
        	return serviceLocator.getBusDataFacade().getById(id);
        }
        catch (Exception ex) {
        	log.debug(ex);        	
        }
        return new BusVO();
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value == null || !(value instanceof BusVO)) {
            return StringUtils.EMPTY;
        }
        if (value instanceof String && "ALL".equalsIgnoreCase((String) value)) {
            return StringUtils.EMPTY;
        }
        BusVO bus = (BusVO) value;
        return String.valueOf(bus.getId());
    }
}
