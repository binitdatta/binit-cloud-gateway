package com.manh.cp.fw.common;


/**
 *
 * Callback to prepopulate Context object with some details upon creation.
 *
 * @see ContextCustomizerRunner
 *
 * @author Palanivelrajan
 * @since 0.2.0
 */
public interface ContextCustomizer
{
    /**
     * Callback method called by {@link ContextCustomizerRunner}. Gives opportunity for the
     * implementation modify the context object.
     */
    void customize(Context context);
}
