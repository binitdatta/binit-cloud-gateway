package com.manh.gateway.config;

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

/**
 * Created by prajan on 1/23/17.
 */
public class OAuthProperties
{
    private Client zuulserver = new Client();

    private Client omnicomponent = new Client();

    private Client authserver = new Client();

    private Client mobile = new Client();

    private Client postman = new Client();

    private Jwt jwt = new Jwt();

    public Client getZuulserver()
    {
        return zuulserver;
    }

    public void setZuulserver(Client zuulserver)
    {
        this.zuulserver = zuulserver;
    }

    public Client getOmnicomponent()
    {
        return omnicomponent;
    }

    public void setOmnicomponent(Client omnicomponent)
    {
        this.omnicomponent = omnicomponent;
    }

    public Client getAuthserver()
    {
        return authserver;
    }

    public void setAuthserver(Client authserver)
    {
        this.authserver = authserver;
    }

    public Client getMobile()
    {
        return mobile;
    }

    public void setMobile(Client mobile)
    {
        this.mobile = mobile;
    }

    public Client getPostman()
    {
        return postman;
    }

    public void setPostman(Client postman)
    {
        this.postman = postman;
    }

    public Jwt getJwt()
    {
        return jwt;
    }

    public void setJwt(Jwt jwt)
    {
        this.jwt = jwt;
    }

    /**
     * Represents a OAuth client.
     */
    public static class Client
    {
        private String clientId;

        private String clientSecret;

        public String getClientId()
        {
            return clientId;
        }

        public void setClientId(String clientId)
        {
            this.clientId = clientId;
        }

        public String getClientSecret()
        {
            return clientSecret;
        }

        public void setClientSecret(String clientSecret)
        {
            this.clientSecret = clientSecret;
        }
    }

    public static class Jwt
    {
        String keystoreFile;

        String keystorePassword;

        String keystoreAlias;

        public String getKeystoreFile()
        {
            return keystoreFile;
        }

        public void setKeystoreFile(String keystoreFile)
        {
            this.keystoreFile = keystoreFile;
        }

        public String getKeystorePassword()
        {
            return keystorePassword;
        }

        public void setKeystorePassword(String keystorePassword)
        {
            this.keystorePassword = keystorePassword;
        }

        public String getKeystoreAlias()
        {
            return keystoreAlias;
        }

        public void setKeystoreAlias(String keystoreAlias)
        {
            this.keystoreAlias = keystoreAlias;
        }
    }
}

