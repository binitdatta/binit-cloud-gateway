package com.manh.gateway.core.plumbing;

/*
 * Copyright &#169; 2020 Manhattan Associates, Inc. All Rights Reserved.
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

/**
 * Represents a List of CustomMetric objects, each representing a specific metrics from the component
 */
public class CustomMetrics implements Serializable
{
    private static final long serialVersionUID = 1L;

    List<CustomMetric> customMetrics = new ArrayList<>();

    /**
     * API to add a customMetric to the list of metrics
     *
     * @param customMetric the custom metric to be added
     * @return this object
     */
    public CustomMetrics addCustomMetric(CustomMetric customMetric)
    {
        customMetrics.add(customMetric);
        return this;
    }

    /**
     * API to all a list of metrics to the list
     *
     * @param customMetrics List of custom metrics to be added
     * @return this object
     */
    public CustomMetrics addAll(List<CustomMetric> customMetrics)
    {
        this.customMetrics.addAll(customMetrics);
        return this;
    }

    public List<CustomMetric> getCustomMetrics()
    {
        return customMetrics;
    }

    public void setCustomMetrics(List<CustomMetric> customMetrics)
    {
        this.customMetrics = customMetrics;
    }

    @Override
    public String toString()
    {
        return String.format("CustomMetrics [customMetrics=%s]", customMetrics);
    }
}
