package com.manh.cp.fw.common;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.util.Assert;

/**
 * Utility to run all defined {@link ContextCustomizer} on a given context.
 *
 * @author Palanivelrajan B
 */
public class ContextCustomizerRunner
{
    private List<ContextCustomizer> customizers;

    public ContextCustomizerRunner(ContextCustomizer... contextCustomizers)
    {
        Assert.notNull(contextCustomizers, "Customizers must not be null");
        this.customizers = Collections.unmodifiableList(new ArrayList<>(Arrays.asList(contextCustomizers)));
    }

    /**
     * Runs all registered {@link ContextCustomizer} on the given {@link Context} object
     */
    public void run(Context context)
    {
        customizers.forEach(contextCustomizer -> contextCustomizer.customize(context));
    }

    /**
     * Same as {@link #run()} but fetches the context from the current thread.
     */
    public void run()
    {
        run(Context.getContext());
    }

    public List<ContextCustomizer> getCustomizers()
    {
        return customizers;
    }

    public void setCustomizers(List<ContextCustomizer> customizers)
    {
        this.customizers = customizers;
    }

}
