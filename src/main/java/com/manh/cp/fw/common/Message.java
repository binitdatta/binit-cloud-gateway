package com.manh.cp.fw.common;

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


import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
//import io.swagger.annotations.ApiModel;

import java.util.Map;

//@ApiModel(value = "Message", description = "Object describing a single validation message.")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Message
{

    @JsonProperty(value = "Type")
    MessageType type;

    @JsonProperty(value = "Code")
    String code;

    @JsonProperty(value = "Description")
    String description;

    @JsonProperty(value = "ShortDescription")
    String shortDescription;

    @JsonProperty(value = "ErrorCode")
    String errorCode;

    @JsonProperty(value = "ErrorField")
    String errorField;

    @JsonProperty(value = "ResourceId")
    String resourceId;

    @JsonProperty(value = "QuickInfo")
    boolean quickInfo;

    @JsonProperty(value = "BusinessKeys")
    Map<String, Object> businessKeys;

    protected Message()
    {

    }

    public Message(MessageType type, String code, String description)
    {
        this.type = type;
        this.code = code;
        this.description = description;
    }

    public Message(MessageType type, String code, String description, String errorCode, String errorField)
    {
        this(type, code, description);
        this.errorCode = errorCode;
        this.errorField = errorField;
    }

    public Message(MessageType type, String code, String description,String shortDescription, String errorCode, String errorField)
    {
        this(type, code, description);
        this.shortDescription = shortDescription;
        this.errorCode = errorCode;
        this.errorField = errorField;
    }

    public Message(MessageType type, String code, String description,String shortDescription, String errorCode, String errorField,String resourceId)
    {
        this(type, code, description);
        this.shortDescription = shortDescription;
        this.errorCode = errorCode;
        this.errorField = errorField;
        this.resourceId=resourceId;
    }


    public Message(MessageType type, String code, String description,String shortDescription, String errorCode, String errorField,String resourceId,boolean quickInfo )
    {
        this(type, code, description);
        this.shortDescription = shortDescription;
        this.errorCode = errorCode;
        this.errorField = errorField;
        this.resourceId=resourceId;
        this.quickInfo=quickInfo;
    }

    public MessageType getType()
    {
        return type;
    }

    public void setType(MessageType type)
    {
        this.type = type;
    }

    public String getCode()
    {
        return code;
    }

    public void setCode(String code)
    {
        this.code = code;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public String getErrorCode()
    {
        return errorCode;
    }

    public void setErrorCode(String errorCode)
    {
        this.errorCode = errorCode;
    }

    public String getErrorField()
    {
        return errorField;
    }

    public void setErrorField(String errorField)
    {
        this.errorField = errorField;
    }

    public String getResourceId()
    {
        return resourceId;
    }

    public void setResourceId(String resourceId)
    {
        this.resourceId = resourceId;
    }

    public Map<String, Object> getBusinessKeys()
    {
        return businessKeys;
    }

    public void setBusinessKeys(Map<String, Object> businessKeys)
    {
        this.businessKeys = businessKeys;
    }

    public boolean isQuickInfo() {
        return quickInfo;
    }

    public void setQuickInfo(boolean quickInfo) {
        this.quickInfo = quickInfo;
    }

    @Override
    public String toString()
    {
        return "Message [type=" + type + ", code=" + code + ", description=" + description + ", shortDescription=" + shortDescription + ", errorCode=" + errorCode
                + ", errorField=" + errorField + ",resourceId=" + resourceId + ",quickInfo=" + quickInfo + ", businessKeys=" + businessKeys + "]";
    }
}

