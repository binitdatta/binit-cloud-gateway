package com.manh.cp.fw.entity.client.dto;

/*
 * Copyright &#169; 2017 Manhattan Associates, Inc.  All Rights Reserved.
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

//import io.swagger.annotations.ApiModelProperty;

public abstract class ProfileBasedDTO extends DomainDTO
{
    private String profileId;

    public void setProfileId(String profileId)
    {
        initProperty("ProfileId");
        this.profileId = profileId;
    }

    @JsonProperty(value = "ProfileId")
//    @ApiModelProperty(name = "ProfileId", allowableValues = "range[0,50]", value = "Profile Id")
    public String getProfileId()
    {
        checkProperty("ProfileId");
        return profileId;
    }

    @Override
    public String toString()
    {
        return "ProfileBasedDTO {" +
                ", profileId='" + profileId + '\'' +
                "} " + super.toString();
    }

}

