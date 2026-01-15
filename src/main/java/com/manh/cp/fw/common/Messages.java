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


import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

//import io.swagger.annotations.ApiModel;

@JsonIgnoreProperties(ignoreUnknown = true)
//@ApiModel(value = "Messages", description = "Object describing a list of validation messages.")
public class Messages
{

    @JsonProperty(value = "Message")
    List<Message> messages;

    public Messages()
    {
        messages = new ArrayList<Message>();
    }

    public List<Message> getMessages()
    {
        return messages;
    }

    public void setMessages(List<Message> messages)
    {
        this.messages = messages;
    }

    public void addMessage(Message message)
    {
        getMessages().add(message);
    }

    public void addMessages(List<Message> messages)
    {
        getMessages().addAll(messages);
    }

    @JsonProperty(value = "Size")
    public long getMessageSize()
    {
        return getMessages().size();
    }

    public long getMessageSize(MessageType messageType)
    {
        return getMessages().stream()
                .filter(message -> (message.getType() != null) && (message.getType().name().equals(messageType.name())))
                .count();
    }

    public boolean hasErrors()
    {
        return (getMessageSize(MessageType.ERROR) > 0) ? true : false;
    }

    public boolean hasWarnings()
    {
        return (getMessageSize(MessageType.WARNING) > 0) ? true : false;
    }

    public boolean hasInfos()
    {
        return (getMessageSize(MessageType.INFO) > 0) ? true : false;
    }

    @Override
    public String toString()
    {
        return "Messages [messages=" + messages + "]";
    }

}
