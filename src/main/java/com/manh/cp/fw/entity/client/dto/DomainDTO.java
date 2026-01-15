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
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

//import org.apache.commons.lang.StringUtils;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

import com.manh.cp.fw.common.Context;
import com.manh.cp.fw.entity.client.support.Action;
import org.apache.commons.lang3.StringUtils;


@JsonIgnoreProperties(ignoreUnknown = true)
@JsonFilter("InitializationFilter")
public abstract class DomainDTO implements Serializable
{
    /**
     * Marker interface for enums of dependent entities defined in the subclasses
     */
    protected interface DependencyEnum
    {}

    /**
     * Map of the dependency name to the action for that dependency
     */
    @JsonProperty(value = "Actions")
    private final Map<String, Action> actionMap = new HashMap<>();

    /**
     * Set the action to control the update/refresh for the given dependency
     * @param dependency DependentEnum key
     * @param action Action to perform
     */
    public void setAction(DependencyEnum dependency, Action action)
    {
        actionMap.put(dependency.toString(), action);
    }

    /**
     * Get the action controlling the update/refresh for the given dependency
     * @param dependency DependentEnum key
     * @return Action value, UPDATE by default
     */
    @JsonIgnore
    public Action getAction(DependencyEnum dependency)
    {
        return actionMap.containsKey(dependency.toString()) ? actionMap.get(dependency.toString()) : Action.UPDATE;
    }

    private String pk;

    private String createdBy;

    private LocalDateTime createdTimestamp;

    private String updatedBy;

    private LocalDateTime updatedTimestamp;

    private String localizedTo;

    private MessagesDTO messages;

    private String exceptionRootCause;

    private Set<String> initializedProperties = new HashSet<>();

    public DomainDTO()
    {
        // Here we pre-initialize all properties in this base class so subclasses won't have to worry
        // about it
        initProperty("PK");
        initProperty("UpdatedBy");
        initProperty("UpdatedTimestamp");
        initProperty("CreatedBy");
        initProperty("CreatedTimestamp");
        initProperty("Messages");
        //This is because the messages is lower case because it comes like that from error controller
        initProperty("messages");
        initProperty("Extended");
        initProperty("ExceptionRootCause");
        initProperty("LocalizedData");
        initProperty("LocalizedDataKVStore");
    }

    protected final void initProperty(String property)
    {
        initializedProperties.add(property);
    }

    protected final void checkProperty(String property)
    {
        if (!initializedProperties.contains(property))
        {
            throw new RuntimeException("Attempt to access uninitialized property: " + property);
        }
    }

    public abstract String getEntityName();

    @JsonIgnore
    public Set<String> getInitializedProperties()
    {
        return Collections.unmodifiableSet(this.initializedProperties);
    }

    public boolean isInitialized(String propertyName)
    {
        return this.initializedProperties.contains(propertyName);
    }

    @JsonProperty(value = "PK")
//    @ApiModelProperty(name = "PK", allowableValues = "range[0,9999999999999999999]", value = "Primary Key")
    public String getPk()
    {
        return pk;
    }

    public void setPk(String pk)
    {
        this.pk = pk;
    }

    @JsonProperty(value = "CreatedBy")
//    @ApiModelProperty(name = "CreatedBy", allowableValues = "range[0,100]", value = "Created By")
    public String getCreatedBy()
    {
        return createdBy;
    }

    public void setCreatedBy(String createdBy)
    {
        this.createdBy = createdBy;
    }

    @JsonProperty(value = "CreatedTimestamp")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
//    @ApiModelProperty(name = "CreatedTimestamp", value = "Created Timestamp", example="2015-10-28T10:15:30 (ISO Date Time Format)")
    public LocalDateTime getCreatedTimestamp()
    {
        return createdTimestamp;
    }

    public void setCreatedTimestamp(LocalDateTime createdTimestamp)
    {
        this.createdTimestamp = createdTimestamp;
    }

    @JsonProperty("UpdatedBy")
//    @ApiModelProperty(name = "UpdatedBy", allowableValues = "range[0,100]", value = "Updated By")
    public String getUpdatedBy()
    {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy)
    {
        this.updatedBy = updatedBy;
    }

    @JsonProperty("UpdatedTimestamp")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
//    @ApiModelProperty(name = "UpdatedTimestamp", value = "Updated Timestamp", example="2015-10-28T10:15:30 (ISO Date Time Format)")
    public LocalDateTime getUpdatedTimestamp()
    {
        return updatedTimestamp;
    }

    public void setUpdatedTimestamp(LocalDateTime updatedTimestamp)
    {
        this.updatedTimestamp = updatedTimestamp;
    }

    @JsonProperty(value = "LocalizedTo")
//    @ApiModelProperty(name = "LocalizedTo", allowableValues = "range[0,20]", value = "")
    public String getLocalizedTo()
    {
        return localizedTo;
    }

    public void setLocalizedTo(String localizedTo)
    {
        this.localizedTo = localizedTo;
    }

    // All entities support the addition of attributes
    private final Map<String, Object> extensions = new HashMap<>();

    @JsonProperty("Extended")
//    @ApiModelProperty(name = "Extended", value = "Extended Properties")
    public Map<String, Object> getExtended()
    {
        return extensions;
    }

    public void setExtended(Map<String, Object> extensions)
    {
        if (extensions != null)
        {
            for(String key : extensions.keySet())
            {
                initProperty(key);
            }
            this.extensions.clear();
            this.extensions.putAll(extensions);
        }
        else
        {
            this.extensions.clear();
        }
    }

    public void setExtended(String name, Object value)
    {
        initProperty(name);
        this.extensions.put(name, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T getExtended(String name)
    {
        checkProperty(name);
        return (T) extensions.get(name);
    }

    @JsonProperty(value = "Messages")
//    @ApiModelProperty(name="Messages", value = "Validation Messages")
    public MessagesDTO getMessages()
    {
        return messages;
    }

    public void setMessages(MessagesDTO messages)
    {
        if(this.messages == null)
        {
            this.messages = messages;
        }
        else if(messages != null)
        {
            this.messages.addMessages(messages.getMessages());
        }
    }

    @JsonIgnore
    @JsonProperty("ExceptionRootCause")
    public String getExceptionRootCause()
    {
        return exceptionRootCause;
    }

    @JsonProperty("rootCause")
    public void setExceptionRootCause(String exceptionRootCause)
    {
        this.exceptionRootCause = exceptionRootCause;
        if(StringUtils.isNotEmpty(exceptionRootCause))
        {
            MessageDTO message = new MessageDTO(MessageTypeDTO.ERROR, "Root Cause", exceptionRootCause);
            if(this.messages == null || this.messages.getMessages() == null)
            {
                this.messages = new MessagesDTO();
                this.messages.addMessage(message);
            }
            else
            {
                this.messages.addMessage(message);
            }
        }
    }

    public boolean isLocalize()
    {
        return Context.getContext().isLocalized();
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;

        DomainDTO domainDTO = (DomainDTO) o;

        if (pk != null ? !pk.equals(domainDTO.pk) : domainDTO.pk != null)
            return false;

        return true;
    }

    @Override
    public int hashCode()
    {
        return pk != null ? pk.hashCode() : 0;
    }

    @Override
    public String toString()
    {
        return "DomainDTO{" +
                "pk=" + pk +
                ", createdBy='" + createdBy + '\'' +
                ", createdTimestamp=" + createdTimestamp +
                ", updatedBy='" + updatedBy + '\'' +
                ", updatedTimestamp=" + updatedTimestamp +
                '}';
    }


}

