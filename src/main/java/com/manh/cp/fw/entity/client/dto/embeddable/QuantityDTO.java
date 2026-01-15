package com.manh.cp.fw.entity.client.dto.embeddable;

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

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.manh.cp.fw.entity.client.dto.UOMDTO;

//import io.swagger.annotations.ApiModel;
//import io.swagger.annotations.ApiModelProperty;

//@ApiModel("Quantity")
@JsonIgnoreProperties(ignoreUnknown = true)
public class QuantityDTO implements Serializable
{
    private Double qty;

    private UOMDTO.KeyDTO uom;

    protected QuantityDTO()
    {
    }

    public QuantityDTO(long qty, UOMDTO.KeyDTO uom)
    {
        this.qty = (double) qty;
        this.uom = uom;
    }

    public QuantityDTO(double qty, UOMDTO.KeyDTO uom)
    {
        this.qty = qty;
        this.uom = uom;
    }

    @JsonProperty(value = "UOM")
    public UOMDTO.KeyDTO getUom()
    {
        return uom;
    }

    public void setUom(UOMDTO.KeyDTO uom)
    {
        this.uom = uom;
    }

    @JsonProperty(value = "Qty")
//    @ApiModelProperty(name = "Qty", allowableValues = "range[0,999999999999.9999]", value = "")
    public Double getQty()
    {
        return qty;
    }

    public void setQty(Double qty)
    {
        this.qty = qty;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;

        QuantityDTO quantity = (QuantityDTO) o;

        if (!qty.equals(quantity.qty))
            return false;
        if (!uom.equals(quantity.uom))
            return false;

        return true;
    }

    @Override
    public int hashCode()
    {
        int result = qty.hashCode();
        result = 31 * result + uom.hashCode();
        return result;
    }

    @Override public String toString()
    {
        return "Quantity{" +
                "qty=" + qty +
                ", uom=" + uom +
                '}';
    }
}

