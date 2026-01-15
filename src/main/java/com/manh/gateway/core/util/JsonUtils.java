package com.manh.gateway.core.util;

/*
 * Copyright &#169; 2016 Manhattan Associates, Inc. All Rights Reserved.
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

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonUtils
{
    private static ObjectMapper objectMapper = new ObjectMapper();

    public static <T> T jsonToType(String json, Class<T> type)
    {
        try
        {
            return objectMapper.readValue(json, type);
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }

    public static Map<String, Object> jsonToMap(String json)
    {
        try
        {
            TypeReference<HashMap<String, Object>> typeRef =
                    new TypeReference<HashMap<String, Object>>()
                    {
                    };

            return objectMapper.readValue(json, typeRef);
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }

    public static String typeToJson(Object type)
    {
        try
        {
            return objectMapper.writeValueAsString(type);
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }

    public static String mapToJson(Map<String, Object> map)
    {
        return typeToJson(map);
    }
}

