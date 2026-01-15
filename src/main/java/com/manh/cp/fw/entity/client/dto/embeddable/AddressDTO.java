package com.manh.cp.fw.entity.client.dto.embeddable;

/*
 * Copyright &#169; 2016 Manhattan Associates, Inc.  All Rights Reserved.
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

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
//import io.swagger.annotations.ApiModel;
//import io.swagger.annotations.ApiModelProperty;

//@ApiModel("Address")
@JsonIgnoreProperties(ignoreUnknown = true)
public class AddressDTO implements Serializable
{

    private String firstName;

    private String lastName;

    private String address1;

    private String address2;

    private String address3;

    private String city;

    private String state;

    private String postalCode;

    private String county;

    private String country;

    private String phone;

    private String email;

    public AddressDTO()
    {
    }

    @JsonProperty(value = "FirstName")
//    @ApiModelProperty(name = "FirstName", allowableValues = "range[0,100]", value = "")
    public String getFirstName()
    {
        return firstName;
    }

    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    @JsonProperty(value = "LastName")
//    @ApiModelProperty(name = "LastName", allowableValues = "range[0,100]", value = "")
    public String getLastName()
    {
        return lastName;
    }

    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }

    @JsonProperty(value = "Address1")
//    @ApiModelProperty(name = "Address1", allowableValues = "range[0,100]", value = "")
    public String getAddress1()
    {
        return address1;
    }

    public void setAddress1(String address1)
    {
        this.address1 = address1;
    }

    @JsonProperty(value = "Address2")
//    @ApiModelProperty(name = "Address2", allowableValues = "range[0,100]", value = "")
    public String getAddress2()
    {
        return address2;
    }

    public void setAddress2(String address2)
    {
        this.address2 = address2;
    }

    @JsonProperty(value = "Address3")
//    @ApiModelProperty(name = "Address3", allowableValues = "range[0,100]", value = "")
    public String getAddress3()
    {
        return address3;
    }

    public void setAddress3(String address3)
    {
        this.address3 = address3;
    }

    @JsonProperty(value = "City")
//    @ApiModelProperty(name = "City", allowableValues = "range[0,100]", value = "")
    public String getCity()
    {
        return city;
    }

    public void setCity(String city)
    {
        this.city = city;
    }

    @JsonProperty(value = "State")
//    @ApiModelProperty(name = "State", allowableValues = "range[0,100]", value = "")
    public String getState()
    {
        return state;
    }

    public void setState(String state)
    {
        this.state = state;
    }

    @JsonProperty(value = "PostalCode")
//    @ApiModelProperty(name = "PostalCode", allowableValues = "range[0,100]", value = "")
    public String getPostalCode()
    {
        return postalCode;
    }

    public void setPostalCode(String postalCode)
    {
        this.postalCode = postalCode;
    }

    @JsonProperty(value = "County")
//    @ApiModelProperty(name = "County", allowableValues = "range[0,100]", value = "")
    public String getCounty()
    {
        return county;
    }

    public void setCounty(String county)
    {
        this.county = county;
    }

    @JsonProperty(value = "Country")
//    @ApiModelProperty(name = "Country", allowableValues = "range[0,100]", value = "")
    public String getCountry()
    {
        return country;
    }

    public void setCountry(String country)
    {
        this.country = country;
    }

    @JsonProperty(value = "Phone")
//    @ApiModelProperty(name = "Phone", allowableValues = "range[0,100]", value = "")
    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    @JsonProperty(value = "Email")
//    @ApiModelProperty(name = "Email", allowableValues = "range[0,100]", value = "")
    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    @Override
    public int hashCode()
    {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((address1 == null) ? 0 : address1.hashCode());
        result = prime * result + ((address2 == null) ? 0 : address2.hashCode());
        result = prime * result + ((address3 == null) ? 0 : address3.hashCode());
        result = prime * result + ((city == null) ? 0 : city.hashCode());
        result = prime * result + ((country == null) ? 0 : country.hashCode());
        result = prime * result + ((county == null) ? 0 : county.hashCode());
        result = prime * result + ((email == null) ? 0 : email.hashCode());
        result = prime * result + ((firstName == null) ? 0 : firstName.hashCode());
        result = prime * result + ((lastName == null) ? 0 : lastName.hashCode());
        result = prime * result + ((phone == null) ? 0 : phone.hashCode());
        result = prime * result + ((postalCode == null) ? 0 : postalCode.hashCode());
        result = prime * result + ((state == null) ? 0 : state.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        AddressDTO other = (AddressDTO) obj;
        if (address1 == null)
        {
            if (other.address1 != null)
                return false;
        }
        else if (!address1.equals(other.address1))
            return false;
        if (address2 == null)
        {
            if (other.address2 != null)
                return false;
        }
        else if (!address2.equals(other.address2))
            return false;
        if (address3 == null)
        {
            if (other.address3 != null)
                return false;
        }
        else if (!address3.equals(other.address3))
            return false;
        if (city == null)
        {
            if (other.city != null)
                return false;
        }
        else if (!city.equals(other.city))
            return false;
        if (country == null)
        {
            if (other.country != null)
                return false;
        }
        else if (!country.equals(other.country))
            return false;
        if (county == null)
        {
            if (other.county != null)
                return false;
        }
        else if (!county.equals(other.county))
            return false;
        if (email == null)
        {
            if (other.email != null)
                return false;
        }
        else if (!email.equals(other.email))
            return false;
        if (firstName == null)
        {
            if (other.firstName != null)
                return false;
        }
        else if (!firstName.equals(other.firstName))
            return false;
        if (lastName == null)
        {
            if (other.lastName != null)
                return false;
        }
        else if (!lastName.equals(other.lastName))
            return false;
        if (phone == null)
        {
            if (other.phone != null)
                return false;
        }
        else if (!phone.equals(other.phone))
            return false;
        if (postalCode == null)
        {
            if (other.postalCode != null)
                return false;
        }
        else if (!postalCode.equals(other.postalCode))
            return false;
        if (state == null)
        {
            if (other.state != null)
                return false;
        }
        else if (!state.equals(other.state))
            return false;
        return true;
    }

    @Override
    public String toString()
    {
        return "AddressDTO [firstName=" + firstName + ", lastName=" + lastName + ", address1=" + address1 + ", address2="
                + address2 + ", address3=" + address3 + ", city=" + city + ", state=" + state + ", postalCode=" + postalCode
                + ", county=" + county + ", country=" + country + ", phone=" + phone + ", email=" + email + "]";
    }

}

