package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IHigh<T extends Tag<T>> extends IInstance<T> {
    default T withHigh(final String high_) {
        return self().attr("high", high_);
    }

    default T withCondHigh(final boolean enable, final String high_) {
        if (enable) {
            self().attr("high", high_);
        }
        return self();
    }
}
