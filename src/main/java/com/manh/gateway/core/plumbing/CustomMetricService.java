package com.manh.gateway.core.plumbing;


/**
 * Service to be implemented by components to return custom metrics on snitch custommetrics call
 */
public interface CustomMetricService
{
    CustomMetrics getCustomMetrics();
}
