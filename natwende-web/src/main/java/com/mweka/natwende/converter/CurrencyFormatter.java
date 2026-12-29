package com.mweka.natwende.converter;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.convert.FacesConverter;

@FacesConverter("CurrencyFormatter")
public class CurrencyFormatter implements Converter {	

	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		throw new ConverterException("We dont do reverse conversions");
	}

	@Override
	 public String getAsString(FacesContext context, UIComponent component, Object value) {
		if (value == null) return "";
		if (value instanceof BigDecimal) {
                    DecimalFormat df = new DecimalFormat("#,##0.00");
			return df.format(value);			
		}
		throw new ConverterException("We only know how to convert BigDecimal");
	}

}
