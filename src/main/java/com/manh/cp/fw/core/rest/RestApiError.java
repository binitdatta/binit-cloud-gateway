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


import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.manh.cp.fw.core.i18n.I18NMessageFactory;

//import io.swagger.annotations.ApiModel;
//import io.swagger.annotations.ApiModelProperty;

/**
 * This class describes the details of an error encountered.
 * You must use {@link RestApiResponseFactory} in order to get an instance of
 * this object.
 * See also: {@link RestApiResponse}
 *
 */
//@ApiModel(value = "RestApiError", description = "Object describing a single error situation.")
public class RestApiError implements Serializable
{

    private static final long serialVersionUID = -5595868779124994981L;

    // Map containing key/value pair to be used for interpolation of the I18N message
//    @ApiModelProperty(notes = "Map containing key/value pair to be used for interpolation of the I18N message", required = false)
    private Map<String, String> messageData = new HashMap<String, String>();

//    @ApiModelProperty(notes = "Simple name of the underlying class responsible for this error", required = false)
    private String resource;

//    @ApiModelProperty(notes = "The message key to be used for I18N support", required = false)
    private String messageKey;

//    @ApiModelProperty(notes = "The I18N message", required = false)
    private String message;

//    @ApiModelProperty(notes = "The stack trace belonging to this error", required = false)
    private String stackTrace;

    public String getStackTrace()
    {
        return stackTrace;
    }

    public void setStackTrace(Throwable cause)
    {
        if (cause != null)
        {
            Writer result = new StringWriter();
            PrintWriter printWriter = new PrintWriter(result);
            cause.printStackTrace(printWriter);
            stackTrace = result.toString();
        }
    }

    protected RestApiError()
    {
    }

    public String getResource()
    {
        return resource;
    }

    public void setResource(String resource)
    {
        this.resource = resource;
    }

    public String getMessageKey()
    {
        List<String> slist = new ArrayList<String>();
        if (messageKey == null)
        {
            if (getResource() != null)
            {
                slist.add(getResource());
            }
            messageKey = StringUtils.join(slist, '.');
        }
        return messageKey;
    }

    public void setMessageKey(String messageKey)
    {
        this.messageKey = messageKey;
        // I18N support
        String I18NMessage = I18NMessageFactory.getLocalizedInterpolatedMessage(messageKey, messageData);
        if(getMessage() == null)
        {
            // Never overwrite a message
            setMessage(I18NMessage);
        }
    }

    public String getMessage()
    {
        return message;
    }

    public void setMessage(String message)
    {
        this.message = message;
    }

    public Map<String, String> getMessageData()
    {
        return messageData;
    }

    public void setMessageData(Map<String, String> messageData)
    {
        this.messageData = messageData;
        // I18N support
        if(messageKey != null)
        {
            String I18NMessage = I18NMessageFactory.getLocalizedInterpolatedMessage(messageKey, messageData);
            setMessage(I18NMessage);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nMessageKey:");
        sb.append(messageKey);
        sb.append("\nMessage:");
        sb.append(message);
        sb.append("\nResource:");
        sb.append(resource);
        sb.append("\nStackTrace:");
        sb.append(stackTrace);
        sb.append("\nMessageData:");
        sb.append(messageData);
        return sb.toString();
    }
}

