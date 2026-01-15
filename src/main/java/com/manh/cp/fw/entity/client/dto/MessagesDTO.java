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
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class MessagesDTO implements Serializable
{
    @JsonProperty(value = "Message")
    List<MessageDTO> messages;

    public MessagesDTO()
    {
        messages = new ArrayList<MessageDTO>();
    }

    public List<MessageDTO> getMessages()
    {
        return messages;
    }

    public void setMessages(List<MessageDTO> messages)
    {
        this.messages = messages;
    }

    public void addMessage(MessageDTO message)
    {
        getMessages().add(message);
    }

    public void addMessages(List<MessageDTO> messages)
    {
        getMessages().addAll(messages);
    }

    @JsonProperty(value = "Size")
    public long getMessageSize()
    {
        return getMessages().size();
    }

    public long getMessageSize(MessageTypeDTO messageType)
    {
        return getMessages().stream()
                .filter(message -> (message.getType() != null) && (message.getType().name().equals(messageType.name())))
                .count();
    }

    public boolean hasErrors()
    {
        return (getMessageSize(MessageTypeDTO.ERROR) > 0) ? true : false;
    }

    public boolean hasWarnings()
    {
        return (getMessageSize(MessageTypeDTO.WARNING) > 0) ? true : false;
    }

    public boolean hasInfos()
    {
        return (getMessageSize(MessageTypeDTO.INFO) > 0) ? true : false;
    }

    @Override
    public String toString()
    {
        return "Messages [messages=" + messages + "]";
    }
}
