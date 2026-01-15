package com.manh.cp.organization.organization.client.dto;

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


import jakarta.annotation.Generated;

import com.manh.cp.fw.annotation.MAInternal;

//import io.swagger.annotations.ApiModel;

@Generated(value = "Generated once by EntityFramework")
//@ApiModel(value="OrganizationContact", description = "Main entity for storing organization contact information.")
public class OrganizationContactDTO extends OrganizationContactBaseDTO
{

    @MAInternal
    public OrganizationContactDTO()
    {
        super();
    }

    public OrganizationContactDTO(OrganizationContactBaseDTO.KeyDTO key)
    {
        super(key);
    }


    /**
     * If fields are added to this subclass, they should be included in this
     * toString() method.
     *
     * @return String representation of object
     */
    @Override
    public String toString()
    {
        return super.toString();
    }
}

