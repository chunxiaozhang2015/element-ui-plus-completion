package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IStep<T extends Tag<T>> extends IInstance<T> {
    default T withStep(final String step_) {
        return self().attr("step", step_);
    }

    default T withCondStep(final boolean enable, final String step_) {
        if (enable) {
            self().attr("step", step_);
        }
        return self();
    }
}
