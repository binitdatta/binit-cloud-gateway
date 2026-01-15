/*
 * Copyright &#169; 2022 Manhattan Associates, Inc. All Rights Reserved.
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
package com.manh.gateway.custommetrics;


import com.manh.gateway.core.plumbing.CustomMetric;
import com.manh.gateway.core.plumbing.CustomMetricService;
import com.manh.gateway.core.plumbing.CustomMetrics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

@Component
public class ZuulServerCustomMetrics implements CustomMetricService
{
    @Autowired
    CallCounters callCounters;

    @Override
    public CustomMetrics getCustomMetrics()
    {
        CustomMetrics customMetrics = new CustomMetrics();
        customMetrics.addAll(collectMetrics());

        return customMetrics;
    }

    protected List<CustomMetric> collectMetrics()
    {
        final List<CustomMetric> metrics = new ArrayList<>();

        metrics.add(createCustomMetric("counter", "allowedThroughExclusionFilter",
                callCounters.allowedThroughExclusionFilter));
        metrics.add(createCustomMetric("counter", "allowedThroughMatchedResourceAccess",
                callCounters.allowedThroughMatchedResourceAcess));
        metrics.add(createCustomMetric("counter", "allowedThroughCatchAllAccess",
                callCounters.allowedThroughCatchAllAccess));
        metrics.add(createCustomMetric("counter", "allowedThroughCachedUserToURIList",
                callCounters.allowedThroughCachedUserToURIList));
        metrics.add(
                createCustomMetric("counter", "allowedAsNoResourcesDefined", callCounters.allowedAsNoResourcesDefined));
        metrics.add(createCustomMetric("counter", "accessDenied", callCounters.accessDenied));
        metrics.add(createCustomMetric("counter", "totalCounter", callCounters.totalCounter));
        metrics.add(createCustomMetric("counter", "totalTimeInSeconds", callCounters.totalTimeInSeconds));
        metrics.add(createCustomMetric("gauge", "incomingRate", callCounters.getIncomingRate()));
        metrics.add(createCustomMetric("gauge", "averageTimePerCheck", callCounters.calculateAverageTimePerCheck()));

        return metrics;
    }

    private CustomMetric createCustomMetric(String type, String nameLabel, Number value)
    {
        CustomMetric m = new CustomMetric("zuulserver_call_counter", value != null ? value.doubleValue() : 0D);
        m.setMetricType(type);
        m.setTimestamp(System.currentTimeMillis());
        m.setLabels(new TreeMap<String, String>()
        {
            {
                put("counterName", nameLabel);
            }
        });

        return m;
    }
}
