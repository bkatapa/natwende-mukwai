package com.mweka.natwende.user.action;

import java.io.Serializable;
import java.util.Map;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named
@SessionScoped
public class ThemeSessionAction implements Serializable {

    private static final long serialVersionUID = 916055190609044881L;
    
    /**
     * Default constructor.
     */
    public ThemeSessionAction() {
    }
    
    public String getLogoFilename(){
	    Map<String, String> parameterMap = (Map<String, String>) FacesContext.getCurrentInstance().getExternalContext().getRequestHeaderMap();
	    return "logo-"+(parameterMap.get("OPERATOR-NAME") == null? "natwende" : parameterMap.get("OPERATOR-NAME"))+".png";
    }
    
    public String getOperatorTheme(){
	    Map<String, String> parameterMap = (Map<String, String>) FacesContext.getCurrentInstance().getExternalContext().getRequestHeaderMap();
	    switch (parameterMap.get("OPERATOR-NAME") == null? "natwende" : parameterMap.get("OPERATOR-NAME")){
		    case "euro":
			return "pepper-grinder";
		    default:
			return /*"paradise-blue";*//*"omega";*//*"home";*/"bootstrap";   
	    }
    }
    
    public String getOperatorName(){
	    Map<String, String> parameterMap = (Map<String, String>) FacesContext.getCurrentInstance().getExternalContext().getRequestHeaderMap();
	    return (parameterMap.get("OPERATOR-NAME") == null? "natwende" : parameterMap.get("OPERATOR-NAME"));
    }
    
    public Map<String, String> getOperatorSettingsMap(){
	    return null;
    }
}
