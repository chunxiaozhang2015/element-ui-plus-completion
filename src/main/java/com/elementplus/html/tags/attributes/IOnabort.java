package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnabort<T extends Tag<T>> extends IInstance<T> {
    default T withOnabort(final String onabort_) {
        return self().attr("onabort", onabort_);
    }

    default T withCondOnabort(final boolean enable, final String onabort_) {
        if (enable) {
            self().attr("onabort", onabort_);
        }
        return self();
    }
}
