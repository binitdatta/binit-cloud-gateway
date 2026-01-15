package com.manh.cp.fw.core.exception;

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


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.manh.cp.fw.common.Message;

@SuppressWarnings("serial")
public class ManhRuntimeException extends RuntimeException
{

    // Map containing key/value pair to be used for interpolation of the I18N
    // message
    private Map<String, String> messageData = new HashMap<String, String>();

    // Key to look up the I18N message
    private String messageKey;

    // Validation result support
    private List<Message> messages;

    // Payload to be send to the caller
    private Object data;

    // The reason of this exception
    private ExceptionReason reason;

    // Suppress original exception stack trace
    private boolean suppressStacktrace;

    /**
     * Constructor
     *
     * @param messageKey
     *            The key used to look up the I18N message
     * @param cause
     *            The reason this exception occurred
     */
    public ManhRuntimeException(String messageKey, Throwable cause)
    {
        super(messageKey, cause);
        this.messageKey = messageKey;
    }

    /**
     * Constructor
     *
     * @param messageKey
     *            The key used to look up the I18N message
     */
    public ManhRuntimeException(String messageKey)
    {
        super(messageKey);
        this.messageKey = messageKey;
    }

    /**
     * Constructor
     *
     * @param cause
     *            The reason this exception occurred
     */
    public ManhRuntimeException(Throwable cause)
    {
        super(cause);
    }

    public Map<String, String> getMessageData()
    {
        return messageData;
    }

    public void setMessageData(Map<String, String> messageData)
    {
        this.messageData = messageData;
    }

    public String getMessageKey()
    {
        return messageKey;
    }

    public void setMessageKey(String messageKey)
    {
        this.messageKey = messageKey;
    }

    public List<Message> getMessages()
    {
        return messages;
    }

    public void setMessages(List<Message> messages)
    {
        this.messages = messages;
    }

    public Object getData()
    {
        return data;
    }

    public void setData(Object data)
    {
        this.data = data;
    }

    public boolean isSuppressStacktrace()
    {
        return suppressStacktrace;
    }

    public void setSuppressStacktrace(boolean suppressStacktrace)
    {
        this.suppressStacktrace = suppressStacktrace;
    }

    public ExceptionReason getReason()
    {
        return (reason != null) ? reason : ExceptionReason.UNEXPECTED_ERROR;
    }

    public void setReason(ExceptionReason reason)
    {
        this.reason = reason;
    }

}
