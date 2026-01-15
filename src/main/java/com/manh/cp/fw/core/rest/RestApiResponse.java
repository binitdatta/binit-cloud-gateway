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


import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.manh.cp.fw.common.Message;
import com.manh.cp.fw.common.Messages;
import com.manh.cp.fw.core.exception.ManhRuntimeException;
import com.manh.cp.fw.core.i18n.I18NMessageFactory;

//import io.swagger.annotations.ApiModel;
//import io.swagger.annotations.ApiModelProperty;

/**
 * This class represents the object that is returned by all RESTful services.
 * This will provide a consistent interface to the caller of a RESTful service.
 * It will contain all error information in the case of an error. Errors are
 * being returned in the form of a list of {@link RestApiError} objects.
 *
 * You must use {@link RestApiResponseFactory} in order to get an instance of
 * this object.
 *
 * @param <T> The object that will be returned by the REST response
 */
//@ApiModel(value = "RestApiResponse", description = "Object returned by all RESTful endpoints.")
public class RestApiResponse<T> implements Serializable
{

    private static final long serialVersionUID = -5595869779124994981L;

    // Is the response a success?
//    @ApiModelProperty(notes = "Whether the response represents a success or an error", required = true)
    private boolean success = true;

//    @ApiModelProperty(notes = "Header contains pagination data if data is list of entities", required = false)
    private RestApiHeader header;

    // The payload
//    @ApiModelProperty(notes = "The payload of the response", required = false)
    private T data;

    // Map containing key/value pair to be used for interpolation of the I18N message
    @JsonIgnore
//    @ApiModelProperty(notes = "Map containing key/value pair to be used for interpolation of the I18N message", required = false)
    private Map<String, String> messageData = new HashMap<String, String>();

    // I18N
//    @ApiModelProperty(notes = "The message key used to resolve I18N messages", required = false)
    private String messageKey;

    // Default message
//    @ApiModelProperty(notes = "The message resolved from the I18N messages", required = false)
    private String message;

    // List of errors encountered (i.e. binding errors)
//    @ApiModelProperty(notes = "List of errors encountered (i.e. binding errors)", required = false)
    private List<RestApiError> errors;

    // List of exceptions encountered
//    @ApiModelProperty(notes = "List of exceptions encountered", required = false)
    private List<RestApiError> exceptions;

    // List of validation error messages inside a Messages object
//    @ApiModelProperty(notes = "List of validation error messages from fw-entity", required = false)
    private Messages messages = new Messages();

    // Root cause
//    @ApiModelProperty(notes = "The root cause of a problem (if any)", required = false)
    private String rootCause;

    // The name of the cloud component that created this object
//    @ApiModelProperty(notes = "The name of the cloud component that created this object", required = false)
    private String cloudComponent;

    // The host name of where the cloud component lives
//    @ApiModelProperty(notes = "The host name of where this cloud component lives", required = false)
    private String cloudComponentHostName;

    // Provide a custom response code. If you want your controller to
    // return this response with this HTTP status code, the controller
    // should use getHttpResponse() as the return value.
    private HttpStatus httpStatus = HttpStatus.OK;

//    @ApiModelProperty(notes = "The origninal requested uri for which the response is", required = false)
    private String requestUri;

    protected RestApiResponse()
    {
        // constructor logic
    }

    @JsonIgnore
    public ResponseEntity<RestApiResponse<T>> getHttpResponse()
    {
        return new ResponseEntity<RestApiResponse<T>>(this, getStatusCode());
    }

    public HttpStatus getStatusCode()
    {
        return httpStatus;
    }

    public void setStatusCode(HttpStatus httpStatus)
    {
        this.httpStatus = httpStatus;
    }

    public boolean isSuccess()
    {
        return success;
    }

    public void setSuccess(boolean isSuccess)
    {
        this.success = isSuccess;
    }

    public RestApiHeader getHeader()
    {
        return header;
    }

    public void setHeader(RestApiHeader header)
    {
        this.header = header;
    }

    public T getData()
    {
        return data;
    }

    public void setData(T data)
    {
        this.data = data;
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

    public Messages getMessages()
    {
        return messages;
    }

    public void setMessages(Messages validationMessages)
    {
        if(validationMessages == null || validationMessages.getMessages() == null || validationMessages.getMessages().isEmpty())
        {
            this.messages = new Messages();
        }
        else
        {
            this.messages.addMessages(validationMessages.getMessages());
        }
    }

    public List<RestApiError> getErrors()
    {
        return (errors != null) ? errors : new ArrayList<RestApiError>();
    }

    public void setErrors(List<RestApiError> errors)
    {
        if(this.errors == null)
            this.errors = errors;
        else
            this.errors.addAll(errors);
    }

    public List<RestApiError> getExceptions()
    {
        return (exceptions != null) ? exceptions : new ArrayList<RestApiError>();
    }

    public void setExceptions(List<RestApiError> exceptions)
    {
        this.exceptions = exceptions;
    }

    public void setException(Throwable cause)
    {
        this.setException(cause, false);
    }

    public void setException(Throwable cause, boolean suppressStacktrace)
    {
        Throwable theCause = cause;
        Throwable theRootCause = cause;
        if (theCause != null)
        {
            List<RestApiError> apiErrors = new ArrayList<RestApiError>();
            while (theCause != null)
            {
                theRootCause = theCause;
                RestApiError apiError = RestApiResponseFactory.getApiError();
                apiError.setResource(theCause.getClass().getSimpleName());
                Map<String, String> messageData = null;
                if (theCause instanceof ManhRuntimeException)
                {
                    messageData = ((ManhRuntimeException) theCause).getMessageData();
                }
                String i18n = I18NMessageFactory.getLocalizedInterpolatedMessage(theCause.getMessage(), messageData);
                apiError.setMessage(i18n);
                if (I18NMessageFactory.isValidMessageKey(theCause.getMessage()))
                {
                    apiError.setMessageKey(theCause.getMessage());
                }
                if(!suppressStacktrace)
                {
                    apiError.setStackTrace(theCause);
                }
                apiErrors.add(apiError);
                theCause = theCause.getCause();
            }
            // Set the root cause
            setRootCause(theRootCause.toString());
            setExceptions(apiErrors);
        }
    }

    public void setBindingErrors(Errors errors)
    {
        if (errors != null)
        {
            List<RestApiError> apiErrors = new ArrayList<RestApiError>();
            List<FieldError> fieldErrors = errors.getFieldErrors();
            for (FieldError fieldError : fieldErrors)
            {
                RestApiError apiError = RestApiResponseFactory.getApiError();
                apiError.setResource(fieldError.getField());
                apiError.setMessage(fieldError.getDefaultMessage());
                if (fieldError.getCodes() != null)
                {
                    apiError.setMessageKey(fieldError.getCodes()[0]);
                }
                apiErrors.add(apiError);
            }
            setErrors(apiErrors);
        }
    }

    public void setValidationErrors(List<Message> validationMessageList)
    {
        if (validationMessageList != null)
        {
            Messages validationMessages = new Messages();
            validationMessages.setMessages(validationMessageList);
            setMessages(validationMessages);
        }
    }

    public String getRootCause()
    {
        return rootCause;
    }

    public void setRootCause(String rootCause)
    {
        this.rootCause = rootCause;
    }

    public String getCloudComponent()
    {
        return cloudComponent;
    }

    public void setCloudComponent(String cloudComponent)
    {
        this.cloudComponent = cloudComponent;
    }

    public String getCloudComponentHostName()
    {
        return cloudComponentHostName;
    }

    public void setCloudComponentHostName(String cloudComponentHostName)
    {
        this.cloudComponentHostName = cloudComponentHostName;
    }

    public String getRequestUri()
    {
        return requestUri;
    }

    public void setRequestUri(String requestUri)
    {
        this.requestUri = requestUri;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Success:");
        sb.append(success);
        sb.append("\nMessageKey:");
        sb.append(messageKey);
        sb.append("\nMessage:");
        sb.append(message);
        sb.append("\nValidationMessages:");
        sb.append(messages);
        sb.append("\nCloudComponent:");
        sb.append(cloudComponent);
        sb.append("\nCloudComponentHostName:");
        sb.append(cloudComponentHostName);
        sb.append("\nErrors:");
        sb.append(errors);
        sb.append("\nExceptions:");
        sb.append(exceptions);
        sb.append("\nRootCause:");
        sb.append(rootCause);
        sb.append("\nHeader:");
        sb.append(header);
        sb.append("\nData:");
        sb.append(data);
        return sb.toString();
    }



}
