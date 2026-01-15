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

//@ApiModel("Dimension")
@JsonIgnoreProperties(ignoreUnknown = true)
public class DimensionDTO implements Serializable
{
    private Double height;

    private Double width;

    private Double length;

    private UOMDTO.KeyDTO uom;

    protected DimensionDTO()
    {
    }

    public DimensionDTO(long height, long width, long length, UOMDTO.KeyDTO uom)
    {
        this.height = (double) height;
        this.width = (double) width;
        this.length = (double) length;
        this.uom = uom;
    }

    public DimensionDTO(double height, double width, double length, UOMDTO.KeyDTO uom)
    {
        this.height = height;
        this.width = width;
        this.length = length;
        this.uom = uom;
    }

    @JsonProperty(value = "Height")
//    @ApiModelProperty(name = "Height", allowableValues = "range[0,999999999999.9999]", value = "")
    public Double getHeight()
    {
        return height;
    }

    public void setHeight(Double height)
    {
        this.height = height;
    }

    @JsonProperty(value = "Width")
//    @ApiModelProperty(name = "Width", allowableValues = "range[0,999999999999.9999]", value = "")
    public Double getWidth()
    {
        return width;
    }

    public void setWidth(Double width)
    {
        this.width = width;
    }

    @JsonProperty(value = "Length")
//    @ApiModelProperty(name = "Length", allowableValues = "range[0,999999999999.9999]", value = "")
    public Double getLength()
    {
        return length;
    }

    public void setLength(Double length)
    {
        this.length = length;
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

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;

        DimensionDTO dimension = (DimensionDTO) o;

        if (!height.equals(dimension.height))
            return false;
        if (!length.equals(dimension.length))
            return false;
        if (!uom.equals(dimension.uom))
            return false;
        if (!width.equals(dimension.width))
            return false;

        return true;
    }

    @Override
    public int hashCode()
    {
        int result = height.hashCode();
        result = 31 * result + width.hashCode();
        result = 31 * result + length.hashCode();
        result = 31 * result + uom.hashCode();
        return result;
    }

    @Override
    public String toString()
    {
        return "Dimension{" +
                "height=" + height +
                ", width=" + width +
                ", length=" + length +
                ", uom=" + uom +
                '}';
    }
}

