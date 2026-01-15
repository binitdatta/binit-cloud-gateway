package com.manh.gateway.core.plumbing;

import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.manh.gateway.core.util.JsonUtils;


/**
 * Represents a single statistic about this component. A statistic contains a name and a value, along with a set of
 * labels (each with a name and a value). The value can be one of the following:
 * <ul>
 * <li>A Double value</li>
 * <li>A Nan (not a number)</li>
 * <li>Positive Infinity</li>
 * <li>Negative Infinity</li>
 * </ul>
 * <b>Note:</b> While this structure is not directly dependent on Prometheus, it is borrowed from the structure defined
 * by Prometheus for more efficient conversion of a statistics value into the
 * <a href="https://prometheus.io/docs/instrumenting/exposition_formats/"> Prometheus text exposition format</a>
 */
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Stat implements Serializable
{
    private String name;

    private Map<String, String> labels = new ConcurrentHashMap<>();

    private Double value = 0D;

    private boolean valueNotANumber = false;

    private boolean valuePositiveInfinity = false;

    private boolean valueNegativeInfinity = false;

    private Long timestamp;

    private boolean customerVisible = false;

    public Stat()
    {
    }

    /**
     * Create the Stat object with a name and a numeric value. For example,
     * <code>new Stat("canceled_orders", 500)</code>
     *
     * @param name Name of the statistic
     * @param value Value of the statistic
     */
    public Stat(String name, Number value)
    {
        this(name, value != null ? value.doubleValue() : 0D);
    }

    /**
     * Create the Stat object with a name and a Double value. For example,
     * <code>new Stat("excess_quantity", 300.40)</code>
     *
     * @param name Name of the statistic
     * @param value Value of the statistic
     */
    public Stat(String name, Double value)
    {
        this.name = name;

        if (value != null)
        {
            this.value = value;
        }
        else
        {
            this.value = 0D;
        }
    }

    /**
     * Add a label to this statistic.
     *
     * @param labelName Name of the label
     * @param labelValue Value of the label
     *
     * @return This Stat object
     */
    public Stat addLabel(String labelName, String labelValue)
    {
        labels.put(labelName, labelValue);

        return this;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public Map<String, String> getLabels()
    {
        return labels;
    }

    public void setLabels(Map<String, String> labels)
    {
        this.labels = labels;
    }

    public Double getValue()
    {
        return value;
    }

    public void setValue(Double value)
    {
        this.value = value;
    }

    public boolean isValueNotANumber()
    {
        return valueNotANumber;
    }

    /**
     * Set the value of this Stat object as a Nan (not a number) if the given argument is true
     *
     * @param valueNotANumber true to set the value of this Stat object as a Nan
     */
    public void setValueNotANumber(boolean valueNotANumber)
    {
        this.valueNotANumber = valueNotANumber;
    }

    public boolean isValuePositiveInfinity()
    {
        return valuePositiveInfinity;
    }

    /**
     * Set the value of this Stat object as +Infinity if the given argument is true
     *
     * @param valuePositiveInfinity true to set the value of this Stat object as +Infinity
     */
    public void setValuePositiveInfinity(boolean valuePositiveInfinity)
    {
        this.valuePositiveInfinity = valuePositiveInfinity;
    }

    public boolean isValueNegativeInfinity()
    {
        return valueNegativeInfinity;
    }

    /**
     * Set the value of this Stat object as -Infinity if the given argument is true
     *
     * @param valueNegativeInfinity true to set the value of this Stat object as -Infinity
     */
    public void setValueNegativeInfinity(boolean valueNegativeInfinity)
    {
        this.valueNegativeInfinity = valueNegativeInfinity;
    }

    public Long getTimestamp()
    {
        return timestamp;
    }

    public void setTimestamp(Long timestamp)
    {
        this.timestamp = timestamp;
    }

    public boolean isCustomerVisible()
    {
        return customerVisible;
    }

    /**
     * Is this stat customer visible? Default is {@code false}.
     *
     * @param customerVisible If set to {@code true}, the resulting metric in Prometheus will be exposed to the customer
     */
    public void setCustomerVisible(boolean customerVisible)
    {
        this.customerVisible = customerVisible;
    }

    public String toJson()
    {
        return JsonUtils.typeToJson(this);
    }

    @Override
    public String toString()
    {
        return toJson();
    }
}
