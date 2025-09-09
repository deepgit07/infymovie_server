package com.infy.utility;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import com.infy.exception.MovieException;

import lombok.extern.log4j.Log4j2;

/**
 * This class is to log exceptions which come while application is running.
 *
 * @author ETA_JAVA
 */

@Component
@Aspect
@Log4j2
public class LoggingAspect {

    @AfterThrowing(pointcut = "execution(* com.infy.service.*Impl.*(..))", throwing = "exception")
    public void logExceptionFromService(MovieException exception) {
        log.error(exception.getMessage(), exception);
    }

}
