package com.manh.cp.fw.common;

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


import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.util.CollectionUtils;

import com.manh.cp.core.AppContext;

public class Context implements Serializable
{
    static Logger logger = LoggerFactory.getLogger(Context.class);

    public static final String separator = "~";

    private boolean buSetupEnabledGlobally;
    private String buSetupEnabledOrganizations;

    public static final String ID = "ContextId";
    public static final String TENANT_ID = "TenantId";
    public static final String ORGANIZATION = "Organization";
    public static final String ORGANIZATION_LIST = "OrganizationList";
    public static final String ALL_ORGS_MARKER = "ALL_ORGS";


    public static final String LOCATION = "Location";
    public static final String USER_LOCALE = "UserLocale";
    public static final String SELECTED_LOCALE = "SelectedLocale";
    public static final String PROVISIONINGPROFILE = "ProvisioningProfile";
    public static final String PROFILE = "Profile";
    public static final String PROFILE_LOOKUP = "ProfileLookup";
    public static final String DISABLE_VALIDATION = "DisableValidation";
    public static final String STORE_PROFILE_TYPE = "StoreProfileType";
    public static final String STORE_PROFILE_TYPE_LOOKUP = "StoreProfileTypeLookup";
    public static final String NODE_PROFILE_TYPE = "NodeProfileType";
    public static final String NODE_PROFILE_TYPE_LOOKUP = "NodeProfileTypeLookup";
    public static final String IS_LOCALIZED = "IsLocalized";

    public static final String X_REQUEST_ID = "x-request-id";
    public static final String ACTIVITY_STREAM_REQUEST_ID = "x-activity-stream-request-id";
    public static final String ACTIVITY_STREAM_CLIENT_REQUEST_ID = "x-activitystream-clientrequestid";
    public static final String ACTIVITY_STREAM_NAMESPACE = "activitystream";


    public static final String VALIDATED_ERROR_CODES = "ValidatedErrorCodes";
    public static final String ERROR_CODES_VALIDATION_NAMESPACE = "ERROR_CODES_VALIDATION";
    public static final String VALIDATED_ALL_ERROR_CODES = "ValidatedAllErrorCodes";

    public static final String SYSTEM_MSG_USER = "system-msg-user@";

    // BusinessUnit headers
    public static final String BUSINESS_UNIT = "SelectedBusinessUnit";
    public static final String BUSINESS_UNIT_LIST = "BusinessUnitList";

    //Additional Attributes Header
    public static final String ADDITIONAL_ATTRIBUTES = "ADDITIONAL_ATTRIBUTES";
    //New Header - underscores_in_headers in NGINX not supported
    public static final String ADDITIONALATTRIBUTES = "AdditionalAttributes";

    public static final String X_TELEPRESENCE_INTERCEPT_ID = "x-telepresence-intercept-id";
    public static final String DEBUG_NAMESPACE = "debug";
    public static final String DEBUG_INTERCEPT_ID = "x-debugInterceptId";

    // Deprecated headers.
    @Deprecated
    public static final String SELECTED_ORGANIZATION = "selectedOrganization";
    @Deprecated
    public static final String SELECTED_LOCATION = "selectedLocation";
    @Deprecated
    public static final String SELECTED_PROVISIONINGPROFILE = "selectedProvisioningProfile";


    // Added for testing
    public static final String TEST_ORGANIZATION_OVERRIDE = "TEST_ORGANIZATION_OVERRIDE";
    public static final String TEST_USER_OVERRIDE = "TEST_USER_OVERRIDE";
    public static final String TEST_ORGANIZATION = "dummyOrg";
    public static final String TEST_USER = "dummyUser";

    private static final ThreadLocal<Context> threadLocal = new InheritableThreadLocal<>();

    private final String id;
    private final String tenantId;
    private final String user;
    private final String organization;
    private final Locale userLocale;
    private final String selectedOrganization;
    private final String selectedLocation;
    private final String selectedProvisioningProfile;
    private final List<String> selectedOrganizationList;
    private final String userTimeZone;
    private String selectedBusinessUnit;
    private final List<String> listOfBusinessUnits;
    private String overriddenBusinessUnitId;
    private String  overridenOrganizationId;
    private String  overridenNodeId;
    private List<String> overridenOrganizationList;
    private String overriddenUser;

    private boolean allBusinessUnitsAccessible;

    private final Map<String, Object> additionalAttributes = new ConcurrentHashMap<>();

    private final StackTraceElement[] stackTraceElements;

    private String storeProfileTypeId;
    private String nodeProfileTypeId;

    private boolean isLocalized = false;

    private List<String> locationList;

    private boolean hasAccessToAllLocations;

    private final TransactionContext transactionContext = new TransactionContext();

    private Context(
            String id,
            String user,
            String organization,
            Locale userLocale,
            String selectedOrganization,
            String selectedLocation,
            String selectedProvisioningProfile,
            List<String> selectedOrganizationList,
            String userTimeZone,
            String selectedBusinessUnit,
            List<String> listOfBusinessUnits)
    {
        this(id, user, organization, userLocale, selectedOrganization, selectedLocation, selectedProvisioningProfile,
                selectedOrganizationList, userTimeZone, selectedBusinessUnit, listOfBusinessUnits, null);
    }

    protected Context(
            String id,
            String user,
            String organization,
            Locale userLocale,
            String selectedOrganization,
            String selectedLocation,
            String selectedProvisioningProfile,
            List<String> selectedOrganizationList,
            String userTimeZone,
            String selectedBusinessUnit,
            List<String> listOfBusinessUnits,
            String tenantId)
    {
        // Moved ahead of setting the context attributes as some of the attributes are conditioned based on certain
        // properties.
        initializeComponentSpecificProperties();

        this.id = StringUtils.isNotEmpty(id) ? id : UUID.randomUUID().toString();
        this.tenantId = StringUtils.isNotEmpty(tenantId) ? tenantId.trim() : null;
        this.user = StringUtils.isNotEmpty(user) ? user.trim() : null;
        this.organization = StringUtils.isNotEmpty(organization) ? organization.trim() : null;
        this.userLocale = (userLocale != null ? userLocale : Locale.ENGLISH);
        this.selectedOrganization =StringUtils.isNotEmpty(selectedOrganization) ? selectedOrganization.trim() : null;
        this.selectedLocation = StringUtils.isNotEmpty(selectedLocation) ? selectedLocation.trim() : null;
        this.selectedProvisioningProfile = StringUtils.isNotEmpty(selectedProvisioningProfile) ? selectedProvisioningProfile.trim() : null;
        this.selectedOrganizationList = selectedOrganizationList;
        this.userTimeZone = StringUtils.isNotEmpty(userTimeZone) ? userTimeZone.trim() : "UTC";
        if(this.isBusinessUnitSetupEnabled())
        {
            this.selectedBusinessUnit = StringUtils.isNotEmpty(selectedBusinessUnit) ? selectedBusinessUnit.trim() : null;
            this.listOfBusinessUnits = listOfBusinessUnits;
        }
        else
        {
            logger.debug("SelectedBusinessUnit and ListOfBusinessUnits are not set as BUSetup is not enabled.");
            this.selectedBusinessUnit = null;
            this.listOfBusinessUnits = null;
        }

        updateMDC(this);

        // Add so that we can find out who is creating the context.
        // Do it only when trace logging is enabled for Context class.
        if(logger.isTraceEnabled())
        {
            this.stackTraceElements = Thread.currentThread().getStackTrace();
        }
        else
        {
            this.stackTraceElements = null;
        }

        // run registered customizers
        runContextRegisteredContextCustomizers();

        logger.trace("Context constructed: " + this);
    }

    private void initializeComponentSpecificProperties()
    {
        ApplicationContext appcontext = AppContext.applicationContext();
        if (appcontext != null)
        {
            Environment env = appcontext.getBean(Environment.class);
            if (env != null)
            {
                this.buSetupEnabledGlobally = Boolean.parseBoolean(env.getProperty("bu.setup.enabled"));
                this.buSetupEnabledOrganizations = env.getProperty("bu.setup.enabled.organizations");
            }
        }
    }

    public String getUser()
    {
        return user;
    }

    public String getOrganization()
    {
        return organization;
    }

    public String getId()
    {
        return id;
    }

    public Locale getUserLocale()
    {
        return userLocale;
    }

    /**
     * @deprecated Use getRelevantOrganizationId instead as it considers overridden Organization as well.
     */
    @Deprecated
    public String getSelectedOrganization()
    {
        return selectedOrganization != null ? selectedOrganization : organization;
    }

    public String getRelevantOrganizationId()
    {
        if(StringUtils.isNotBlank(getOverridenOrganizationId()))
        {
            return getOverridenOrganizationId();
        }
        else
        {
            return selectedOrganization != null ? selectedOrganization : organization;
        }
    }

    /**
     * @deprecated Use getRelevantNodeId instead as it considers overridden Node as well.
     */
    @Deprecated
    public String getSelectedLocation()
    {
        return selectedLocation;
    }

    public String getRelevantNodeId()
    {
        if(StringUtils.isNotBlank(getOverridenNodeId()))
        {
            return getOverridenNodeId();
        }
        else
        {
            return selectedLocation;
        }
    }

    /**
     * Returns the selected provisioning profile. If the organization is overridden then this method returns null as
     * the default selected provisioning profile might no longer be applicable for the overridden organization. If
     * the organization is not overridden then this method returns the default selected provisioning profile.
     */
    public String getSelectedProvisioningProfile()
    {
        if(StringUtils.isNotBlank(overridenOrganizationId))
        {
            return null;
        }
        else
        {
            return selectedProvisioningProfile;
        }
    }


    public List<String> getSelectedOrganizationList()
    {
        return selectedOrganizationList;
    }

    public String getUserTimeZone()
    {
        return userTimeZone;
    }

    public String getStoreProfileTypeId()
    {
        return storeProfileTypeId;
    }

    public void setStoreProfileTypeId(String storeProfileTypeId)
    {
        this.storeProfileTypeId = storeProfileTypeId;
        updateMDC(this);
    }

    public String getNodeProfileTypeId()
    {
        return nodeProfileTypeId;
    }

    public void setNodeProfileTypeId(String nodeProfileTypeId)
    {
        this.nodeProfileTypeId = nodeProfileTypeId;
        updateMDC(this);
    }

    public String getSelectedBusinessUnit()
    {
        if (isBusinessUnitSetupEnabled())
        {
            return selectedBusinessUnit;
        }
        return null;
    }

    public String getRelevantBusinessUnitId()
    {
        if (isBusinessUnitSetupEnabled())
        {
            if (StringUtils.isNotBlank(getOverriddenBusinessUnitId()))
            {
                return getOverriddenBusinessUnitId();
            }
            else
            {
                return selectedBusinessUnit;
            }
        }
        return null;
    }

    public List<String> getListOfExcludedBusinessUnits()
    {
        List<String> excludedBUList = (List<String>) getTransactionAttribute("USER_BUSINESS_UNITS",
                "EXCLUDED_BUSINESS_UNITS");
        return !CollectionUtils.isEmpty(excludedBUList) ? excludedBUList : Collections.emptyList();
    }

    /**
     *
     * This will make selectedBusinessUnit = null. Its caller's responsibility to set
     * OverriddenBusinessUnit incase if they need BU specific details.
     *
     */
    public void enableCrossBusinessUnit()
    {
        this.selectedBusinessUnit = null;
        updateMDC(this);
    }

    public List<String> getListOfBusinessUnits()
    {
        if (isBusinessUnitSetupEnabled())
        {
            return listOfBusinessUnits;
        }
        return null;
    }

    public String getOverriddenBusinessUnitId()
    {
        if (isBusinessUnitSetupEnabled())
        {
            return overriddenBusinessUnitId;
        }
        return null;
    }

    public void setOverriddenBusinessUnitId(String overriddenBusinessUnitId)
    {
        if (isBusinessUnitSetupEnabled())
        {
            this.overriddenBusinessUnitId = overriddenBusinessUnitId;
            if (StringUtils.isNotBlank(this.overriddenBusinessUnitId))
            {
                if (!StringUtils.equalsIgnoreCase(this.selectedBusinessUnit, this.overriddenBusinessUnitId))
                {
                    setAdditionalAttribute("BusinessUnit", "IsBUOverridden", new Boolean(true));
                }
            }
            else
            {
                removeAdditionalAttribute("BusinessUnit", "IsBUOverridden");
            }
        }
        updateMDC(this);
    }

    public String getOverridenOrganizationId()
    {
        return overridenOrganizationId;
    }

    public void setOverridenOrganizationId(String overridenOrganizationId)
    {
        setOverridenOrganizationId(overridenOrganizationId, false);
        updateMDC(this);
    }

    public void setOverridenOrganizationId(String overridenOrganizationId, boolean overrideUser)
    {
        this.overridenOrganizationId = overridenOrganizationId;
        if (overrideUser && !StringUtils.equalsIgnoreCase(this.selectedOrganization, this.overridenOrganizationId))
        {
            this.overriddenUser = SYSTEM_MSG_USER + overridenOrganizationId;
        }
        else
        {
            this.overriddenUser = null;
        }
        updateMDC(this);
    }

    public String getOverridenUser()
    {
        return overriddenUser;

    }

    /**
     * Returns the relevant user. Overridden user can only be set by overriding the organization. Hence, if the
     * user is overridden then this method returns the overridden user. Otherwise this method returns the default user.
     */
    public String getRelevantUser()
    {
        if(StringUtils.isNotBlank(overriddenUser))
        {
            return overriddenUser;
        }
        else
        {
            return user;
        }
    }

    /**
     * Returns the primary organization of the relevant user. If the organization is overridden and the user is / isn't
     * overridden then this method returns the overridden organization. If the organization isn't overridden then this
     * method returns the default organization (and not the selected organization).
     */
    public String getRelevantUserPrimaryOrganizationId()
    {
        if(StringUtils.isNotBlank(overridenOrganizationId))
        {
            return overridenOrganizationId;
        }
        else
        {
            return organization;
        }
    }

    public List<String> getOverridenOrganizationList()
    {
        return overridenOrganizationList;
    }

    public void setOverridenOrganizationList(List<String> overridenOrganizationList)
    {
        this.overridenOrganizationList = overridenOrganizationList;
        updateMDC(this);
    }

    public List<String> getRelevantOrganizationList()
    {
        if(getOverridenOrganizationList() != null && !getOverridenOrganizationList().isEmpty() )
        {
            return getOverridenOrganizationList();
        }
        else
        {
            return getSelectedOrganizationList();
        }
    }

    public String getOverridenNodeId()
    {
        return overridenNodeId;
    }

    public void setOverridenNodeId(String overridenNodeId)
    {
        this.overridenNodeId = overridenNodeId;
        updateMDC(this);
    }

    private List<String> getBUEnabledOrganizations()
    {
        if (StringUtils.isNotBlank(buSetupEnabledOrganizations))
        {
            return Arrays.asList(buSetupEnabledOrganizations.toLowerCase().split("\\s*,\\s*"));
        }
        return new ArrayList<String>();
    }

    public boolean isBusinessUnitSetupEnabled()
    {
        return (buSetupEnabledGlobally || getBUEnabledOrganizations()
                .contains(this.getRelevantOrganizationId() == null? StringUtils.EMPTY : this.getRelevantOrganizationId().toLowerCase()));
    }

    public boolean isAllBusinessUnitsAccessible()
    {
        return allBusinessUnitsAccessible;
    }

    public void setAllBusinessUnitsAccessible(boolean allBusinessUnitsAccessible)
    {
        this.allBusinessUnitsAccessible = allBusinessUnitsAccessible;
        updateMDC(this);
    }

    public boolean isLocalized()
    {
        return isLocalized;
    }

    public void setIsLocalized(boolean isLocalized)
    {
        this.isLocalized = isLocalized;
        updateMDC(this);
    }

    public List<String> getLocationList()
    {
        return locationList;
    }

    public void setLocationList(List<String> locationList)
    {
        this.locationList = locationList;
        updateMDC(this);
    }

    public boolean isHasAccessToAllLocations()
    {
        return hasAccessToAllLocations;
    }

    public void setHasAccessToAllLocations(boolean hasAccessToAllLocations)
    {
        this.hasAccessToAllLocations = hasAccessToAllLocations;

        //CFW-12012:hasAccessToAllLocations is ON then no need to load all locations.
        if (hasAccessToAllLocations)
        {
            this.locationList.clear();
        }

        updateMDC(this);
    }

    /**
     * This will return the value from additionalAttributes Map.
     * @param namespace
     * @param additionalAttributeName
     * @return
     */
    public <T> T getAdditionalAttribute(String namespace, String additionalAttributeName)
    {
        return (T) this.additionalAttributes.get(createKey(namespace, additionalAttributeName));
    }

    /**
     * additionalAttribute mechanism is used to pass additional information
     * for execution between components. This will be passed as HTTP Header and AWPF flow.
     * We are assuming that this will not have more than 15/20 entries.
     * @param namespace
     * @param additionalAttributeName
     * @param additionalAttributeValue
     */
    public void setAdditionalAttribute(String namespace, String additionalAttributeName, Object additionalAttributeValue)
    {
        this.additionalAttributes.put(createKey(namespace, additionalAttributeName), additionalAttributeValue);
        updateMDC(this);
    }

    /**
     * remove specific attribute from Map.
     * @param additionalAttributeName
     */
    public void removeAdditionalAttribute(String namespace, String additionalAttributeName)
    {
        this.additionalAttributes.remove(createKey(namespace, additionalAttributeName));
        updateMDC(this);
    }

    /**
     * This will return the additionalAttribute Map. Map will have list of additional attributes.
     * @return Map
     */
    public Map<String, Object> getAdditionalAttributes()
    {
        return Collections.unmodifiableMap(additionalAttributes);
    }

    /**
     * Get all additional attributes for the given namespace
     *
     * @param namespace
     *            Attribute namespace for which the attributes are requested
     * @return Map containing attribute name as key and attribute value as value.
     * @throws IllegalArgumentException
     *             if either namespace is null or empty or blank
     */
    public Map<String, Object> getAdditionalAttributes(String namespace)
    {
        if(StringUtils.isBlank(namespace))
        {
            throw new IllegalArgumentException("namespace cannot be null or empty");
        }

        Map<String, Object> map = new HashMap<>();

        for(String key : additionalAttributes.keySet())
        {
            String t = namespace + separator;

            if(key.startsWith(t))
            {
                map.put(key.substring(t.length()), additionalAttributes.get(key));
            }
        }

        return map;
    }

    /**
     * This method returns the Localized Locale Code based on userLocale.
     * It will return :
     * If country code is not present, then it will return en.
     * If country code is present, then it will return en-GB.
     * @return
     */
    public String getLocalizedLanguage()
    {
        if(StringUtils.isNotEmpty(userLocale.getCountry()))
        {
            return userLocale.getLanguage() + "-" + userLocale.getCountry();
        }
        else
        {
            return userLocale.getLanguage();
        }
    }

    /**
     * Set a transaction attribute with the given name and value under the given namespace.
     *
     * @param namespace
     *            Namespace under which this attribute is created
     * @param name
     *            Attribute name
     * @param value
     *            Attribute value (null allowed)
     * @return This Context instance
     * @throws IllegalArgumentException
     *             if either the namespace or the name is null or empty
     */
    public Context setTransactionAttribute(String namespace, String name, Object value)
    {
        transactionContext.put(namespace, name, value);
        updateMDC(this);
        return this;
    }

    /**
     * Get the transaction attribute identified by the given namespace and name
     *
     * @param namespace
     *            Namespace under which the attribute is expected
     * @param name
     *            Attribute name
     * @return Value of the given attribute (null possible), or null, if the attribute is not found
     * @throws IllegalArgumentException
     *             if either the namespace or the name is null or empty
     */
    public <T> T getTransactionAttribute(String namespace, String name)
    {
        return transactionContext.get(namespace, name);
    }

    /**
     * Get all transaction attributes under the given namespace
     *
     * @param namespace
     *            Namespace under which the attributes are expected
     * @return Map containing attribute name as key and attribute value as value
     * @throws IllegalArgumentException
     *             if the namespace is null or empty
     */
    public Map<String, Object> getTransactionAttributes(String namespace)
    {
        return transactionContext.get(namespace);
    }

    /**
     * Remove the transaction attribute identified by the given namespace and name
     *
     * @param namespace
     *            Namespace under which the attribute is expected
     * @param name
     *            Attribute name
     * @return This Context instance
     * @throws IllegalArgumentException
     *             if either the namespace or the name is null or empty
     */
    public Context removeTransactionAttribute(String namespace, String name)
    {
        transactionContext.remove(namespace, name);
        updateMDC(this);
        return this;
    }

    /**
     * Remove all transaction attributes under the given namespace
     *
     * @param namespace
     *            Namespace under which the attributes are expected
     * @return This Context instance
     * @throws IllegalArgumentException
     *             if the namespace is null or empty
     */
    public Context removeTransactionAttributes(String namespace)
    {
        transactionContext.clear(namespace);
        updateMDC(this);
        return this;
    }

    /**
     * Updates the logging MDC from the given context.
     */
    private static void updateMDC(Context fromContext)
    {
        if (fromContext != null)
        {
            MDC.put("cid", Optional.ofNullable(fromContext.getId()).orElse(StringUtils.EMPTY));
            MDC.put("relevantOrgId", Optional.ofNullable(fromContext.getRelevantOrganizationId()).orElse(StringUtils.EMPTY));
            MDC.put("relevantBusinessUnitId", Optional.ofNullable(fromContext.getRelevantBusinessUnitId()).orElse(
                    StringUtils.EMPTY));
            MDC.put("user", Optional.ofNullable(fromContext.getUser()).orElse(StringUtils.EMPTY));
            MDC.put("tenantId", Optional.ofNullable(fromContext.getTenantId()).orElse(StringUtils.EMPTY));
            MDC.put("relevantNodeId", Optional.ofNullable(fromContext.getRelevantNodeId()).orElse(StringUtils.EMPTY));
        }
    }

    /**
     * Force create a new Context and set it in the current thread local.
     * This method will create a new context regardless of whether there
     * is an existing (previously set) Context present or not. If a Context
     * already exists for this thread local, calling this method will
     * wipe out the current instance of the Context, and set a new value.
     * Consequently, this would also mean that any existing transaction
     * attributes set for the current Context will also get wiped out.
     *
     * @param user
     *            User's unique ID
     * @param organization
     *            Organization's unique ID
     * @return The newly created Context object
     */
    public static Context renewContext(String user, String organization)
    {
        return renewContext(null, user, organization);
    }

    /**
     * Force create a new Context and set it in the current thread local.
     * This method will create a new context regardless of whether there
     * is an existing (previously set) Context present or not. If a Context
     * already exists for this thread local, calling this method will
     * wipe out the current instance of the Context, and set a new value.
     * Consequently, this would also mean that any existing transaction
     * attributes set for the current Context will also get wiped out.
     *
     * @param user
     *            User's unique ID
     * @param organization
     *            Organization's unique ID
     * @param id (optional)
     *            existing context's unique ID
     * @return The newly created Context object
     */
    public static Context renewContext(String id, String user, String organization)
    {
        return RestrictedContextWithTenantCreator.renewContext(id, user, organization, null);
    }

    public static Context renewContext(String id, String user, String organization, Locale userLocale,
                                       String selectedOrganization, String selectedStore, String selectedProvisioningProfile)
    {
        return RestrictedContextWithTenantCreator.renewContext(id, user, organization, userLocale, selectedOrganization,
                selectedStore, selectedProvisioningProfile, null, null, null, null, null);

    }

    public static Context renewContext(String id, String user, String organization, Locale userLocale,
                                       String selectedOrganization, String selectedStore, String selectedProvisioningProfile,
                                       List<String> selectedOrganizationList)
    {
        return RestrictedContextWithTenantCreator.renewContext(id, user, organization, userLocale, selectedOrganization,
                selectedStore, selectedProvisioningProfile, selectedOrganizationList, null, null, null, null);

    }

    public static Context renewContext(String id, String user, String organization, Locale userLocale,
                                       String selectedOrganization, String selectedStore, String selectedProvisioningProfile,
                                       List<String> selectedOrganizationList, String userTimeZone)
    {
        return RestrictedContextWithTenantCreator.renewContext(id, user, organization, userLocale, selectedOrganization,
                selectedStore, selectedProvisioningProfile, selectedOrganizationList, userTimeZone, null, null, null);

    }

    public static Context renewContext(String id, String user, String organization, Locale userLocale,
                                       String selectedOrganization, String selectedStore, String selectedProvisioningProfile,
                                       List<String> selectedOrganizationList, String userTimeZone, String selectedBusinessUnit,
                                       List<String> selectedBusinessUnitList)
    {
        return RestrictedContextWithTenantCreator.renewContext(id, user, organization, userLocale, selectedOrganization,
                selectedStore, selectedProvisioningProfile, selectedOrganizationList, userTimeZone, selectedBusinessUnit,
                selectedBusinessUnitList, null);
    }

    /**
     * Get the Context instance from the current thread local
     *
     * @return Context instance from the current thread local
     */
    public static Context getContext()
    {
        Context ctx = threadLocal.get();
        return ctx;
    }

    /**
     * Set a Context instance on the current thread local.
     *
     * @param ctx
     *            Newly created Context instance
     */
    static Context setContext(Context ctx)
    {
        threadLocal.set(ctx);
        updateMDC(ctx);
        return ctx;
    }

    /**
     * Remove the current context from the current thread.
     * This method should only be called just before the thread is complete.
     */
    public static void removeContext()
    {
        threadLocal.remove();
    }

    /**
     * There is nothing like a primary location. Use {@link #selectedLocation}
     */
    @Deprecated
    public String getLocation()
    {
        return selectedLocation;
    }

    /**
     * Too many methods to get the context. use {@link #renewContext(String, String)}
     */
    @Deprecated
    public static Context getContext(String user, String org)
    {
        return Context.renewContext(user, org);
    }

    /**
     * Convenient method to create a Test context, which sets the org = dummyOrg and user = dummyUser
     * Note : Use this api only in "component-test"
     */
    public static Context createTestContext()
    {
        return renewContext(TEST_USER, TEST_ORGANIZATION);
    }

    /**
     * If a stack trace is set, this method will get it.
     * Stack trace will be set only if the log level for Context class is set to TRACE
     * @return
     */
    public StackTraceElement[] getStackTraceElements()
    {
        return stackTraceElements;
    }

    @Override
    public String toString()
    {
        return ToStringBuilder.reflectionToString(this);

//        return String.format("Context [id=%s, user=%s, organization=%s, userLocale=%s, transactionContext=%s]",
//                id, user, organization, userLocale, transactionContext);
    }

    /**
     * If running inside a Spring Boot environment, run all the registered
     * customizers.
     */
    private void runContextRegisteredContextCustomizers()
    {
        ConfigurableApplicationContext context = AppContext.configurableApplicationContext();

        // Only if the context is not null and active, do this.
        if(context != null && context.isActive() )
        {
            try
            {
                // See if we have
                ContextCustomizerRunner contextCustomizerRunner = context.getBean(ContextCustomizerRunner.class);
                contextCustomizerRunner.run(this);
            }
            catch(BeansException beansException)
            {
                logger.trace("Not able to locate ContextCustomizerRunner bean in the context. ", beansException);
            }

        }
    }

    private String createKey(String namespace, String additionalAttributeName)
    {

        if (!StringUtils.isBlank(namespace) && !StringUtils.contains(namespace, "~")
                && !StringUtils.isBlank(additionalAttributeName) && !StringUtils.contains(additionalAttributeName, "~"))
        {
            return namespace + separator + additionalAttributeName;
        }
        else
        {
            throw new IllegalArgumentException(
                    "namespace and additionalAttributeName must be non-null, non-empty Strings and should not have ~");
        }
    }

    public String getTenantId() {
        return tenantId;
    }

}
