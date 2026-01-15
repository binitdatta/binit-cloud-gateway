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


/**
 * Represents a single custom metric from components. A CustomMetric contains a name and a value, along with a set of
 * labels (each with a name and a value). The value has to be Double value.
 */
public class CustomMetric extends Stat
{
    private String metricType;

    public CustomMetric()
    {
    }

    /**
     * Creates CustomMetric object with a name and a value CustomMetric(OrderCount,20)
     *
     * @param name Name of the metric
     * @param value Value of the metric
     */
    public CustomMetric(String name, Double value)
    {
        super(name, value);
    }

    public String getMetricType()
    {
        return metricType;
    }

    /**
     * Set the metric type (Counter/Gauge)
     *
     * @param metricType the metric type to set.
     */
    public void setMetricType(String metricType)
    {
        this.metricType = metricType;
    }
}

