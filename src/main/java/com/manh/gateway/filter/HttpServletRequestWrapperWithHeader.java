package com.manh.gateway.filter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;

import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

public class HttpServletRequestWrapperWithHeader extends HttpServletRequestWrapper {
    private final Map<String, String> customHeaders;

    public HttpServletRequestWrapperWithHeader(HttpServletRequest request, String headerName, String headerValue) {
        super(request);
        this.customHeaders = new HashMap<>();
        this.customHeaders.put(headerName, headerValue);
    }

    @Override
    public String getHeader(String name) {
        String headerValue = customHeaders.get(name);
        return headerValue != null ? headerValue : super.getHeader(name);
    }

    @Override
    public Enumeration<String> getHeaderNames() {
        var headerNames = Collections.list(super.getHeaderNames());
        headerNames.addAll(customHeaders.keySet());
        return Collections.enumeration(headerNames);
    }

    @Override
    public Enumeration<String> getHeaders(String name) {
        String headerValue = customHeaders.get(name);
        if (headerValue != null) {
            return Collections.enumeration(Collections.singletonList(headerValue));
        }
        return super.getHeaders(name);
    }
}

