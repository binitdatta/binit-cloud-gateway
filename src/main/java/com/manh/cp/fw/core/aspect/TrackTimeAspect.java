package com.manh.cp.fw.core.aspect;

/*
 * Copyright &#169; 2015 Manhattan Associates, Inc.  All Rights Reserved.
 *
 * Confidential, Proprietary and Trade Secrets Notice
 *
 * Use of this software is governed by a license agreement. This software
 * contains confidential, proprietary and trade secret information of
 * Manhattan Associates, Inc. and is protected under United States and
 * international copyright and other intellectual property laws. Use, disclosure,
 * reproduction, modification, distribution, or storage in a retrieval system in
 * any form or by any means is prohibited without the prior express written
 * permission of Manhattan Associates, Inc.
 *
 * Manhattan Associates, Inc.
 * 2300 Windy Ridge Parkway, 10th Floor
 * Atlanta, GA 30339 USA
 */

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.manh.cp.fw.core.annotation.TrackTime;


/**
 * This aspect will wrap itself around all methods that are annotated by the
 * {@link TrackTime} annotation. It will log the time it took to complete the
 * method and whether an exception was thrown.
 *
 */
@Aspect
@Component
public class TrackTimeAspect
{

    private static final Logger logger = LoggerFactory.getLogger(TrackTimeAspect.class);

    @Pointcut("execution(@com.manh.cp.fw.core.annotation.TrackTime * *(..) )")
    public void aroundAnnotatedMethods() {}

    @Around("aroundAnnotatedMethods()")
    public Object around(ProceedingJoinPoint point) throws Throwable
    {
        TrackTime annotation = MethodSignature.class.cast(point.getSignature()).getMethod()
                .getAnnotation(TrackTime.class);
        if (!enabled(annotation.value()))
        {
            // Don't bother
            return point.proceed();
        }

        // Looks like we are good to go
        boolean isExceptionThrown = false;
        long start = System.currentTimeMillis();
        Object result = null;
        try
        {
            result = point.proceed();
        }
        catch (Throwable ex)
        {
            // Exception has been thrown. Make a note and re-throw
            isExceptionThrown = true;
            throw ex;
        }
        finally
        {
            // Time to log our results
            StringBuilder sb = new StringBuilder();
            sb.append("\n>>>TrackTime\nSignature: ");
            sb.append(point.getSignature().toLongString());
            sb.append("\nExecution Time: ");
            sb.append(System.currentTimeMillis() - start);
            sb.append(" milliseconds");
            sb.append("\nException Thrown: ");
            sb.append((isExceptionThrown) ? "Yes" : "No");
            if (!annotation.skipArgs())
            {
                sb.append(argsAsString(point.getArgs()));
            }
            if (!annotation.skipResult())
            {
                sb.append("\nReturn: ");
                sb.append(result);
            }
            sb.append("\n<<<TrackTime");
            log(annotation.value(), sb.toString());
        }

        return result;
    }

    private static String argsAsString(Object[] args)
    {
        StringBuilder sb = new StringBuilder();
        if (args != null && args.length > 0)
        {
            for (int xx = 0; xx < args.length; xx++)
            {
                sb.append("\nargs[");
                sb.append(xx);
                sb.append("]=");
                sb.append((args[xx] != null) ? args[xx].toString() : "null");
            }
        }
        return sb.toString();
    }

    /**
     * Log one line.
     *
     * @param level
     *            Level of logging
     * @param message
     *            Message to log
     */
    private static void log(final int level, final String message)
    {
        if (level == TrackTime.TRACE)
        {
            logger.trace(message);
        }
        else if (level == TrackTime.DEBUG)
        {
            logger.debug(message);
        }
        else if (level == TrackTime.INFO)
        {
            logger.info(message);
        }
        else if (level == TrackTime.WARN)
        {
            logger.warn(message);
        }
        else if (level == TrackTime.ERROR)
        {
            logger.error(message);
        }
    }

    /**
     * Log level is enabled?
     *
     * @param level
     *            Level of logging
     * @return TRUE if enabled
     */
    private static boolean enabled(final int level)
    {
        boolean enabled;
        if (level == TrackTime.TRACE)
        {
            enabled = logger.isTraceEnabled();
        }
        else if (level == TrackTime.DEBUG)
        {
            enabled = logger.isDebugEnabled();
        }
        else if (level == TrackTime.INFO)
        {
            enabled = logger.isInfoEnabled();
        }
        else if (level == TrackTime.WARN)
        {
            enabled = logger.isWarnEnabled();
        }
        else
        {
            enabled = true;
        }
        return enabled;
    }

}

