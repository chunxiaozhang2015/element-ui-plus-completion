package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnerror<T extends Tag<T>> extends IInstance<T> {
    default T withOnerror(final String onerror_) {
        return self().attr("onerror", onerror_);
    }

    default T withCondOnerror(final boolean enable, final String onerror_) {
        if (enable) {
            self().attr("onerror", onerror_);
        }
        return self();
    }
}
