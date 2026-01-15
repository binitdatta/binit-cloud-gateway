package com.manh.cp.fw.entity.client.dto.embeddable;

/*
 *  Copyright &#169; 2019 Manhattan Associates, Inc.  All Rights Reserved.
 *
 *  Confidential, Proprietary and Trade Secrets Notice
 *
 *  Use of this software is governed by a license agreement. This software
 *  contains confidential, proprietary and trade secret information of
 *  Manhattan Associates, Inc. and is protected under United States and
 *  international copyright and other intellectual property laws. Use, disclosure,
 *  reproduction, modification, distribution, or storage in a retrieval system in
 *  any form or by any means is prohibited without the prior express written
 *  permission of Manhattan Associates, Inc.
 *
 *  Manhattan Associates, Inc.
 *  2300 Windy Ridge Parkway, 10th Floor
 *  Atlanta, GA 30339 USA
 *
 */


import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

//import io.swagger.annotations.ApiModel;
//import io.swagger.annotations.ApiModelProperty;

//@ApiModel("Contact")
@JsonIgnoreProperties(ignoreUnknown = true)
public class ContactDTO extends AddressDTO implements Serializable
{
    private String prefix;

    private String title;

    private String department;

    private String company;

    private String mobilePhone;

    private String fax;

    private String alternateEmail;

    private String notes;

    private String alternateFirstName;

    private String alternateLastName;

    public ContactDTO()
    {
    }

    @JsonProperty(value = "Prefix")
//    @ApiModelProperty(name = "Prefix", allowableValues = "range[0,20]", value = "")
    public String getPrefix()
    {
        return prefix;
    }

    public void setPrefix(String prefix)
    {
        this.prefix = prefix;
    }

    @JsonProperty(value = "Title")
//    @ApiModelProperty(name = "Title", allowableValues = "range[0,50]", value = "")
    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    @JsonProperty(value = "Department")
//    @ApiModelProperty(name = "Department", allowableValues = "range[0,50]", value = "")
    public String getDepartment()
    {
        return department;
    }

    public void setDepartment(String department)
    {
        this.department = department;
    }

    @JsonProperty(value = "Company")
//    @ApiModelProperty(name = "Company", allowableValues = "range[0,50]", value = "")
    public String getCompany()
    {
        return company;
    }

    public void setCompany(String company)
    {
        this.company = company;
    }

    @JsonProperty(value = "MobilePhone")
//    @ApiModelProperty(name = "MobilePhone", allowableValues = "range[0,50]", value = "")
    public String getMobilePhone()
    {
        return mobilePhone;
    }

    public void setMobilePhone(String mobilePhone)
    {
        this.mobilePhone = mobilePhone;
    }

    @JsonProperty(value = "Fax")
//    @ApiModelProperty(name = "Fax", allowableValues = "range[0,50]", value = "")
    public String getFax()
    {
        return fax;
    }

    public void setFax(String fax)
    {
        this.fax = fax;
    }

    @JsonProperty(value = "AlternateEmail")
//    @ApiModelProperty(name = "AlternateEmail", allowableValues = "range[0,100]", value = "")
    public String getAlternateEmail()
    {
        return alternateEmail;
    }

    public void setAlternateEmail(String alternateEmail)
    {
        this.alternateEmail = alternateEmail;
    }

    @JsonProperty(value = "Notes")
//    @ApiModelProperty(name = "Notes", allowableValues = "range[0,750]", value = "")
    public String getNotes()
    {
        return notes;
    }

    public void setNotes(String notes)
    {
        this.notes = notes;
    }

    @JsonProperty(value = "AlternateFirstName")
//    @ApiModelProperty(name = "AlternateFirstName", allowableValues = "range[0,100]", value = "")
    public String getAlternateFirstName()
    {
        return alternateFirstName;
    }

    public void setAlternateFirstName(String alternateFirstName)
    {
        this.alternateFirstName = alternateFirstName;
    }

    @JsonProperty(value = "AlternateLastName")
//    @ApiModelProperty(name = "AlternateLastName", allowableValues = "range[0,100]", value = "")
    public String getAlternateLastName()
    {
        return alternateLastName;
    }

    public void setAlternateLastName(String alternateLastName)
    {
        this.alternateLastName = alternateLastName;
    }

    @Override
    public int hashCode()
    {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((prefix == null) ? 0 : prefix.hashCode());
        result = prime * result + ((title == null) ? 0 : title.hashCode());
        result = prime * result + ((department == null) ? 0 : department.hashCode());
        result = prime * result + ((company == null) ? 0 : company.hashCode());
        result = prime * result + ((mobilePhone == null) ? 0 : mobilePhone.hashCode());
        result = prime * result + ((fax == null) ? 0 : fax.hashCode());
        result = prime * result + ((alternateEmail == null) ? 0 : alternateEmail.hashCode());
        result = prime * result + ((notes == null) ? 0 : notes.hashCode());
        result = prime * result + ((alternateFirstName == null) ? 0 : alternateFirstName.hashCode());
        result = prime * result + ((alternateLastName == null) ? 0 : alternateLastName.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj)
        {
            return true;
        }

        if (obj == null)
        {
            return false;
        }

        if (getClass() != obj.getClass())
        {
            return false;
        }

        ContactDTO other = (ContactDTO) obj;
        if (prefix == null)
        {
            if (other.prefix != null)
            {
                return false;
            }
        }
        else if (!prefix.equals(other.prefix))
        {
            return false;
        }

        if (title == null)
        {
            if (other.title != null)
            {
                return false;
            }
        }
        else if (!title.equals(other.title))
        {
            return false;
        }

        if (department == null)
        {
            if (other.department != null)
            {
                return false;
            }
        }
        else if (!department.equals(other.department))
        {
            return false;
        }

        if (company == null)
        {
            if (other.company != null)
            {
                return false;
            }
        }
        else if (!company.equals(other.company))
        {
            return false;
        }

        if (mobilePhone == null)
        {
            if (other.mobilePhone != null)
            {
                return false;
            }
        }
        else if (!mobilePhone.equals(other.mobilePhone))
        {
            return false;
        }

        if (fax == null)
        {
            if (other.fax != null)
            {
                return false;
            }
        }
        else if (!fax.equals(other.fax))
        {
            return false;
        }

        if (alternateEmail == null)
        {
            if (other.alternateEmail != null)
            {
                return false;
            }
        }
        else if (!alternateEmail.equals(other.alternateEmail))
        {
            return false;
        }

        if (notes == null)
        {
            if (other.notes != null)
            {
                return false;
            }
        }
        else if (!notes.equals(other.notes))
        {
            return false;
        }

        if (alternateFirstName == null)
        {
            if (other.alternateFirstName != null)
            {
                return false;
            }
        }
        else if (!alternateFirstName.equals(other.alternateFirstName))
        {
            return false;
        }

        return true;
    }

    @Override
    public String toString()
    {
        return "ContactDTO [fax=" + fax + ", mobilePhone=" + mobilePhone + ", prefix=" + prefix + ", title="
                + title + ", department=" + department + ", company=" + company + ", notes=" + notes
                + ", alternateEmail=" + alternateEmail + ", alternateFirstName=" + alternateFirstName
                + ", alternateLastName=" + alternateLastName +"]";
    }
}
