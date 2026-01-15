package com.manh.cp.fw.common;


import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TransactionContext implements Serializable
{
    private static final String separator = "~";

    private final Map<String, Object> attributes = new ConcurrentHashMap<>();

    /**
     * Put a new attribute in this TransactionContext.
     *
     * @param namespace
     *            Attribute namespace under which this attribute is created
     * @param attributeName
     *            Attribute name; must be unique under the given namespace
     * @param attributeValue
     *            Attribute value (null allowed)
     * @return This TransactionContext instance
     * @throws IllegalArgumentException
     *             if either namespace or attributeName are null or empty
     */
    TransactionContext put(String namespace, String attributeName, Object attributeValue)
    {
        // TODO validate the arguments per requirements

        attributes.put(createKey(namespace, attributeName), attributeValue);

        return this;
    }

    /**
     * Check to see if a transaction attribute for the given namespace and name exists
     *
     * @param namespace
     *            Attribute namespace under which this attribute is expected
     * @param attributeName
     *            Attribute name
     * @return true if the given attribute exists in this namespace; false otherwise
     * @throws IllegalArgumentException
     *             if either namespace or attributeName are null or empty
     */
    boolean has(String namespace, String attributeName)
    {
        return attributes.containsKey(createKey(namespace, attributeName));
    }

    /**
     * Get the value of the given attribute for the given namespace
     *
     * @param namespace
     *            Attribute namespace under which this attribute is expected
     * @param attributeName
     *            Attribute name
     * @return Value of the attribute (could be null), or null, if the requested attribute is not found
     * @throws IllegalArgumentException
     *             if either namespace or attributeName are null or empty
     */
    @SuppressWarnings("unchecked")
    <T> T get(String namespace, String attributeName)
    {
        return (T) attributes.get(createKey(namespace, attributeName));
    }

    /**
     * Get all attributes for the given namespace
     *
     * @param namespace
     *            Attribute namespace for which the attributes are requested
     * @return Map containing attribute name as key and attribute value as value.
     * @throws IllegalArgumentException
     *             if either namespace is null or empty
     */
    Map<String, Object> get(String namespace)
    {
        if(namespace == null || namespace.isEmpty())
        {
            throw new IllegalArgumentException("namespace cannot be null or empty");
        }

        Map<String, Object> map = new HashMap<>();

        for(String key : attributes.keySet())
        {
            String t = namespace + separator;

            if(key.startsWith(t))
            {
                map.put(key.substring(t.length()), attributes.get(key));
            }
        }

        return map;
    }

    /**
     * Remove the attribute with the given attribute name and namespace
     *
     * @param namespace
     *            Attribute namespace under which this attribute is expected
     * @param attributeName
     *            Attribute name
     * @return This TransactionContext instance
     * @throws IllegalArgumentException
     *             if either namespace or attributeName are null or empty
     */
    TransactionContext remove(String namespace, String attributeName)
    {
        attributes.remove(createKey(namespace, attributeName));

        return this;
    }

    /**
     * Clear all attributes under the given namepace.
     *
     * @param namespace
     *            Attribute namespace for which the attributes are expected to be cleared
     * @return This TransactionContext instance
     * @throws IllegalArgumentException
     *             if either namespace is null or empty
     */
    TransactionContext clear(String namespace)
    {
        if(namespace == null || namespace.isEmpty())
        {
            throw new IllegalArgumentException("namespace cannot be null or empty");
        }

        for(String key : attributes.keySet())
        {
            String t = namespace + separator;

            if(key.startsWith(t))
            {
                attributes.remove(key.substring(t.length()));
            }
        }

        return this;
    }

    /**
     * Clear this TransactionContext (remove all attributes under all namespaces)
     *
     * @return This TransactionContext instance
     */
    TransactionContext clear()
    {
        attributes.clear();

        return this;
    }

    private String createKey(String namespace, String attributeName)
    {
        if(
                namespace != null && ! namespace.isEmpty() &&
                        attributeName != null && ! attributeName.isEmpty()
        )
        {
            return namespace + separator + attributeName;
        }
        else
        {
            throw new IllegalArgumentException(
                    "namepsace and attributeName must be non-null, non-empty Strings");
        }
    }

    @Override
    public String toString()
    {
        StringBuilder builder = new StringBuilder();
        builder.append("TransactionContext [attributes=");
        for (Map.Entry<String, Object> entry : attributes.entrySet())
        {
            if (entry.getKey().equalsIgnoreCase("SECURITY~OAUTH_TOKEN"))
            {
                String securityToken = entry.getValue().toString().toUpperCase();
                if (securityToken.length() > 8)
                {
                    builder.append(entry.getKey() + "=" + securityToken.substring(0, securityToken.length() - 8) + ", ");
                }
                else
                {
                    builder.append(entry.getKey() + "=" + securityToken + ", ");
                }
            }
            else
            {
                builder.append(entry.getKey() + "=" + entry.getValue() + ", ");
            }
        }
        builder.append("]");
        return builder.toString();
    }
}

