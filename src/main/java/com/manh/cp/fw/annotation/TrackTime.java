package com.manh.cp.fw.annotation;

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

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * This annotation is an indicator whether the method should participate in
 * monitoring how long (in milliseconds) it takes before responding back to the
 * caller. The time and whether an exception was thrown. The method signature
 * will also be logged. It is possible to tell when to log this information by
 * specifying a log level. Whether the arguments and result is logged is also
 * configurable. This annotation is observed by {@link com.manh.cp.fw.core.aspect.TrackTimeAspect}
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface TrackTime
{

    /**
     * TRACE level of logging.
     */
    int TRACE = 0;

    /**
     * DEBUG level of logging.
     */
    int DEBUG = 1;

    /**
     * INFO level of logging.
     */
    int INFO = 2;

    /**
     * WARN level of logging.
     */
    int WARN = 3;

    /**
     * ERROR level of logging.
     */
    int ERROR = 4;

    /**
     * Level of logging.
     * @return trackTime
     */
    int value() default TrackTime.INFO;

    /**
     * Skip logging of result?
     * @return skipResult
     */
    boolean skipResult() default false;

    /**
     * Skip logging of arguments?
     * @return skipArgs
     */
    boolean skipArgs() default false;

}

