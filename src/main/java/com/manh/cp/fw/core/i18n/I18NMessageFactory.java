package com.manh.cp.fw.core.i18n;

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

import java.util.Locale;
import java.util.Map;


import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

/**
 * This factory is to be used for I18N support. It will use the message key to
 * perform a lookup of the real message. That message is than interpolated using
 * the map given.
 *
 */
@Component
public class I18NMessageFactory
{
    private static final String VALD_MSG_KEY_REGEX = "^[a-zA-Z0-9]+(([:]{2}+|[\\.])[a-zA-Z0-9]+){1,}$";

    private static final Logger log = LoggerFactory.getLogger(I18NMessageFactory.class);

    @Autowired
    private MessageSource msgSource;

    private static MessageSource messageSource;

    public I18NMessageFactory()
    {
        log.info("I18NFactory created.");
    }

    /**
     * The idea here is to hand over a bean to a static field after bean is
     * configured by spring.
     */
    @PostConstruct
    public void init()
    {
        I18NMessageFactory.messageSource = msgSource;
    }

    public void setMessageSource(MessageSource messageSource)
    {
        this.msgSource = messageSource;
    }

    public static boolean isValidMessageKey(String msgKey)
    {
        return (msgKey != null && msgKey.matches(VALD_MSG_KEY_REGEX));
    }

    /**
     * This method looks up the I18N message and interpolates the message as
     * needed. The key specified in the map is expected to be placed within the
     * message surrounded by curly braces. I.e. {key}
     *
     * @param msgKey The message to be localized
     * @param messageData The data to be interpolated in the localized message.
     * @return The localized interpolated message or the key itself if no
     *         message was found.
     */
    public static String getLocalizedInterpolatedMessage(String msgKey, Map<String, String> messageData)
    {
        String i18n = msgKey;
        if (messageSource != null && i18n != null)
        {
            // Use it
            Locale locale = LocaleContextHolder.getLocale();
            i18n = messageSource.getMessage(msgKey, null, msgKey, locale);
            // Interpolate
            if (messageData != null && !messageData.isEmpty() && i18n != null)
            {
                for (Map.Entry<String, String> entry : messageData.entrySet())
                {
                    if(entry != null && entry.getValue() != null)
                    {
                        StringBuffer token = new StringBuffer("\\{");
                        token.append(entry.getKey());
                        token.append("\\}");
                        i18n = i18n.replaceAll(token.toString(), entry.getValue());
                    }
                }
            }
        }
        return i18n;
    }

}

