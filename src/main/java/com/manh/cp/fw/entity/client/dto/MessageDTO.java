package com.manh.cp.fw.entity.client.dto;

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

import com.fasterxml.jackson.annotation.JsonProperty;

public class MessageDTO implements Serializable
{
    @JsonProperty(value = "Type")
    MessageTypeDTO type;

    @JsonProperty(value = "Code")
    String code;

    @JsonProperty(value = "Description")
    String description;

    protected MessageDTO()
    {

    }

    public MessageDTO(MessageTypeDTO type, String code, String description)
    {
        this.type = type;
        this.code = code;
        this.description = description;
    }

    public MessageTypeDTO getType()
    {
        return type;
    }

    public void setType(MessageTypeDTO type)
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

    @Override
    public String toString()
    {
        return "Message [type=" + type + ", code=" + code + ", description=" + description + "]";
    }
}
