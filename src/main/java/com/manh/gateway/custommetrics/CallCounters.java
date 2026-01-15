/*
 * Copyright &#169; 2021 Manhattan Associates, Inc. All Rights Reserved.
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

import com.google.common.util.concurrent.AtomicDouble;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicLong;

@Component
public class CallCounters
{

    long firstTimeInMillis = 0;

    AtomicLong allowedThroughExclusionFilter = new AtomicLong();

    AtomicLong allowedThroughMatchedResourceAcess = new AtomicLong();

    AtomicLong allowedThroughCatchAllAccess = new AtomicLong();

    AtomicLong allowedThroughCachedUserToURIList = new AtomicLong();

    AtomicLong allowedAsNoResourcesDefined = new AtomicLong();

    AtomicLong accessDenied = new AtomicLong();

    AtomicLong totalCounter = new AtomicLong();

    AtomicDouble totalTimeInSeconds = new AtomicDouble();

    AtomicDouble incomingRate = new AtomicDouble();

    public static final Logger logger = LoggerFactory.getLogger(CallCounters.class);

    public void incrementAllowedThroughExclusionFilter(long startTime, String message)
    {
        allowedThroughExclusionFilter.incrementAndGet();
        incrementTotal(startTime, message);
    }

    public void incrementAllowedThroughMatchedResourceAcess(long startTime, String message)
    {
        allowedThroughMatchedResourceAcess.incrementAndGet();
        incrementTotal(startTime, message);
    }

    public void incrementAllowedThroughCatchAllAccess(long startTime, String message)
    {
        allowedThroughCatchAllAccess.incrementAndGet();
        incrementTotal(startTime, message);
    }

    public void incrementAllowedThroughCachedUserToURIList(long startTime, String message)
    {
        allowedThroughCachedUserToURIList.incrementAndGet();
        incrementTotal(startTime, message);
    }

    public void incrementAccessDenied(long startTime, String message)
    {
        accessDenied.incrementAndGet();
        incrementTotal(startTime, message);
    }

    public void incrementAllowedAsNoResourcesDefined(long startTime, String message)
    {
        allowedAsNoResourcesDefined.incrementAndGet();
        incrementTotal(startTime, message);
    }

    public double getIncomingRate()
    {
        return incomingRate.get();
    }

    public double calculateAverageTimePerCheck()
    {
        return (totalCounter.longValue() > 0 ? totalTimeInSeconds.doubleValue() * 1000 / totalCounter.longValue() : 0);
    }

    private void incrementTotal(long startTime, String message)
    {
        long total = totalCounter.incrementAndGet();
        if (total == 1)
        {
            // first call to the system
            firstTimeInMillis = startTime;
        }

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        totalTimeInSeconds.addAndGet(1.0 * duration / 1000.0);

        if (duration > 300)
        {
            // if taking more than 300ms
            logger.info(String.format(" Took %d milliseconds to do resource check. Check finished at step: %s",
                    duration, message));
        }

        // this will print this log approx every 5 minute based on call volumes coming in..at 15 per second
        if (total % 301 == 1)
        {
            incomingRate.set(total * 1000.0 / (endTime - firstTimeInMillis));

            logger.info(String.format("Total calls so far: %d, Allowed on exclusion filters: %d," +
                    "Allowed on Matching resources: %d, Allowed with cached URI list %d, " +
                    "Allowed on catch all access: %d, Access Denied: %d," +
                    "Allowed as no resources defined: %d, Total time taken: %.2f seconds," +
                    " Average time per check: %.2f milliseconds," +
                    " Cumulative request rate: %.3f per second",
                    totalCounter.longValue(), allowedThroughExclusionFilter.longValue(),
                    allowedThroughMatchedResourceAcess.longValue(),
                    allowedThroughCachedUserToURIList.longValue(),
                    allowedThroughCatchAllAccess.longValue(),
                    accessDenied.longValue(),
                    allowedAsNoResourcesDefined.longValue(),
                    totalTimeInSeconds.doubleValue(),
                    calculateAverageTimePerCheck(),
                    incomingRate.get()));
        }
    }
}
