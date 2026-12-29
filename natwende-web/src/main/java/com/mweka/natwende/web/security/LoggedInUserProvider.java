package com.mweka.natwende.web.security;

import com.mweka.natwende.exceptions.UserNotFoundException;
import com.mweka.natwende.cdi.LoggedInUser;
import com.mweka.natwende.user.vo.UserVO;
import com.mweka.natwende.service.util.ServiceLocator;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import io.quarkus.security.identity.SecurityIdentity;

public class LoggedInUserProvider {

    @Inject
    private ServiceLocator serviceLocator;

    @Inject
    private SecurityIdentity securityIdentity;

    @Produces
    @LoggedInUser
    public UserVO getCurrentUser() {
        if (securityIdentity.isAnonymous()) {
            return null;
        }
        try {
            return serviceLocator.getUserDataFacade()
                    .getUserByPrincipalName(securityIdentity.getPrincipal().getName());
        } catch (UserNotFoundException exception) {
            return null;
        }
    }

    public ServiceLocator getServiceLocator() {
        return serviceLocator;
    }

    public void setServiceLocator(ServiceLocator serviceLocator) {
        this.serviceLocator = serviceLocator;
    }
}
