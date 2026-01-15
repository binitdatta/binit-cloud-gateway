package com.manh.cp.fw.core.rest;

/*
 * Copyright &#169; 2016 Manhattan Associates, Inc.  All Rights Reserved.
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

//import io.swagger.annotations.ApiModel;
//import io.swagger.annotations.ApiModelProperty;

//@ApiModel(value = "RestApiHeader", description = "Object describing a pagination data.")
public class RestApiHeader implements Serializable
{

//    @ApiModelProperty(notes = "total number of records fetched for given filter criteria query", required = false)
    private String totalCount;

//    @ApiModelProperty(notes = "current page of given filter criteria query", required = false)
    private int page = 0;

//    @ApiModelProperty(notes = "number of records fetched per page", required = false)
    private int size = 0;

    public RestApiHeader()
    {
    }

    public RestApiHeader(int page,int size)
    {
        this.page = page;
        this.size = size;
    }

    public String getTotalCount()
    {
        return totalCount;
    }

    public void setTotalCount(String totalNoRecords)
    {
        this.totalCount = totalNoRecords;
    }

    public int getPage()
    {
        return page;
    }

    public void setPage(int page)
    {
        this.page = page;
    }

    public int getSize()
    {
        return size;
    }

    public void setSize(int size)
    {
        this.size = size;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("\nPage:");
        sb.append(page);
        sb.append("\nSize:");
        sb.append("size");
        sb.append("\nTotalCount:");
        sb.append(totalCount);
        return sb.toString();
    }
}
