package com.mweka.natwende.service.util;

import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.InvocationContext;
import org.apache.commons.logging.Log;

public class MethodLoggingInterceptor {

    @Inject
    private Log log;
    
    @AroundInvoke
    public Object intercept(InvocationContext context) throws Exception {

        log.info("SimpleInterceptor - Logging BEFORE calling method :" + context.getMethod().getName());
        Object result = context.proceed();
        log.info("SimpleInterceptor - Logging AFTER calling method :" + context.getMethod().getName());

        return result;
    }

}
