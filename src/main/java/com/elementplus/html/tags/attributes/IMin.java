package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IMin<T extends Tag<T>> extends IInstance<T> {
    default T withMin(final String min_) {
        return self().attr("min", min_);
    }

    default T withCondMin(final boolean enable, final String min_) {
        if (enable) {
            self().attr("min", min_);
        }
        return self();
    }
}
