package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnseeking<T extends Tag<T>> extends IInstance<T> {
    default T withOnseeking(final String onseeking_) {
        return self().attr("onseeking", onseeking_);
    }

    default T withCondOnseeking(final boolean enable, final String onseeking_) {
        if (enable) {
            self().attr("onseeking", onseeking_);
        }
        return self();
    }
}
