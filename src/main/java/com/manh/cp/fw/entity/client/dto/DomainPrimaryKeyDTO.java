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

//package com.manh.cp.fw.entity.client.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;
//import io.swagger.annotations.ApiModel;

//@ApiModel("PrimaryKey")
public class DomainPrimaryKeyDTO implements Serializable
{
    private String pk;

    public DomainPrimaryKeyDTO()
    {

    }

    public DomainPrimaryKeyDTO(String pk)
    {
        this.pk = pk;
    }

    @JsonProperty(value = "PK")
    public String getPk()
    {
        return pk;
    }

    public void setPk(String pk)
    {
        this.pk = pk;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;

        DomainPrimaryKeyDTO that = (DomainPrimaryKeyDTO) o;

        return !(pk != null ? !pk.equals(that.pk) : that.pk != null);

    }

    @Override
    public int hashCode()
    {
        return pk != null ? pk.hashCode() : 0;
    }

    @Override
    public String toString()
    {
        return "DomainPrimaryKeyDTO{" +
                "pk=" + pk +
                '}';
    }
}

