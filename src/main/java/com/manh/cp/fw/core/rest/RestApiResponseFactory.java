package com.manh.cp.fw.core.rest;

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

import java.net.InetAddress;
import java.net.UnknownHostException;

import com.manh.cp.fw.common.Context;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import com.manh.cp.fw.core.annotation.TrackTime;

/**
 * This class creates an ApiResponse object. An ApiResponse is an object that
 * will be returned by all our RESTful services to provide a consistent
 * interface to the caller.
 *
 * See also: {@link RestApiResponse} and {@link RestApiError}
 *
 */
@Component
public class RestApiResponseFactory implements InitializingBean
{
    private static final Logger log = LoggerFactory.getLogger(RestApiResponseFactory.class);

    // the name space used by the error handler framework to store messages
    static final String ERROR_HANDLER = "ErrorHandler";

    // the name used by the error handler framework to store messages
    static final String MESSAGES = "Messages";

    @Autowired
    private ApplicationContext applicationContext;

    private static String cloudComponentName;
    private static String cloudComponentHostName;

    public RestApiResponseFactory()
    {
        // Needed for instantiation by Spring

    }
    /**
     * The idea here is to hand over things to static fields after this bean is
     * configured by Spring.
     */
    @Override
    public void afterPropertiesSet() throws Exception
    {
        // In a springboot environment, this will have the correct application name.
        // Refer to ContextIdApplicationContextInitializer which this up in springboot startup.
        cloudComponentName = applicationContext.getId();
        try
        {
            cloudComponentHostName = InetAddress.getLocalHost().getHostName();
        }
        catch (UnknownHostException e)
        {
            // Make a note of this issue.
            log.warn("Failed to determine the host name of this container!");
        }

    }

    @TrackTime(TrackTime.DEBUG)
    public static <T> RestApiResponse<T> getApiResponse(Class<T> type)
    {
        return getApiResponse((T) null);
    }

    /**
     * Creates a populated <code>RestApiResponse</code> that contains the data
     * provided.
     *
     * @deprecated Deprecated in favor of
     *      {@link #getApiResponse(T data)}.
     *
     * @param type
     *      Definition of <code>Class</code> type for use by java templates
     * @param data
     *      Data object to be stored in the created
     *      <code>RestApiResponse</code>.
     * @return
     *      <code>RestApiResponse</code> containing the data provided.
     */
    @Deprecated
    @TrackTime(TrackTime.DEBUG)
    public static <T> RestApiResponse<T> getApiResponse(Class<T> type, Object data)
    {
        return getApiResponse((T) data);
    }

    /**
     * Creates a populated <code>RestApiResponse</code> that contains the data
     * provided.
     *
     * @param data
     *      Data object to be stored in the created RestApiResponse.
     * @return
     *      RestApiResponse containing the data provided.
     */
    @TrackTime(TrackTime.DEBUG)
    public static <T> RestApiResponse<T> getApiResponse(T data)
    {
        RestApiResponse<T> response = new RestApiResponse<T>();
        response.setCloudComponent(cloudComponentName);
        response.setCloudComponentHostName(cloudComponentHostName);
        response.setData(data);

        // copy messages stored as transaction attribute in the context by the error handler framework.
        Context context = Context.getContext();
        if (context != null)
        {
            response.setMessages(context.getTransactionAttribute(ERROR_HANDLER, MESSAGES));
        }

        return response;
    }

    public static RestApiError getApiError()
    {
        RestApiError response = new RestApiError();
        return response;
    }

}

