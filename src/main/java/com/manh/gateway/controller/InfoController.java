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
package com.manh.gateway.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/zuulserver")
public class InfoController
{

    @Value("${ribbon.ReadTimeout:60000}")
    private Integer readTimeout;

    @RequestMapping(value = "/request/readtimeout",
                    method = RequestMethod.GET,
                    produces = {
                            MediaType.APPLICATION_JSON_VALUE })
    public Integer getReadTimeout()
    {
        return readTimeout;
    }
}
