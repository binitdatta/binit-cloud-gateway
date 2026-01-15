package com.manh.cp.fw.common;


import java.util.List;
import java.util.Locale;

import org.springframework.util.StringUtils;


class RestrictedContextWithTenantCreator
{

    /**
     * Restricted method using tenant. Do not use without executive approval! Force create a new Context and set it in
     * the current thread local. This method will create a new context regardless of whether there is an existing
     * (previously set) Context present or not. If a Context already exists for this thread local, calling this method
     * will wipe out the current instance of the Context, and set a new value. Consequently, this would also mean that
     * any existing transaction attributes set for the current Context will also get wiped out.
     *
     * @param id
     *            (optional) existing context's unique ID
     * @param user
     *            User's unique ID
     * @param organization
     *            Organization's unique ID
     * @param tenantId
     * @return The newly created Context object
     */
    protected static Context renewContext(String id, String user, String organization, String tenantId)
    {
        return renewContext(id, user, organization, null, null, null, null, null, null, null, null, tenantId);
    }

    /**
     * Restricted method using tenant. Do not use without executive approval! Force create a new Context and set it in
     * the current thread local. This method will create a new context regardless of whether there is an existing
     * (previously set) Context present or not. If a Context already exists for this thread local, calling this method
     * will wipe out the current instance of the Context, and set a new value. Consequently, this would also mean that
     * any existing transaction attributes set for the current Context will also get wiped out.
     *
     * @param id
     *            (optional) existing context's unique ID
     * @param user
     *            User's unique ID
     * @param organization
     *            Organization's unique ID
     * @param userLocale
     * @param selectedOrganization
     * @param selectedStore
     * @param selectedProvisioningProfile
     * @param selectedOrganizationList
     * @param userTimeZone
     * @param selectedBusinessUnit
     * @param selectedBusinessUnitList
     * @param tenantId
     * @return The newly created Context object
     */
    protected static Context renewContext(String id, String user, String organization, Locale userLocale,
                                          String selectedOrganization, String selectedStore, String selectedProvisioningProfile,
                                          List<String> selectedOrganizationList, String userTimeZone, String selectedBusinessUnit,
                                          List<String> selectedBusinessUnitList, String tenantId)
    {

        if (StringUtils.isEmpty(tenantId))
        {
            if (Context.getContext() != null)
            {
                tenantId = Context.getContext().getTenantId();
            }
        }
        return Context.setContext(new Context(id, user, organization, userLocale, selectedOrganization, selectedStore,
                selectedProvisioningProfile, selectedOrganizationList, userTimeZone, selectedBusinessUnit,
                selectedBusinessUnitList, tenantId));
    }

}
