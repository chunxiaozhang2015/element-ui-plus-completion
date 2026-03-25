package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnseeked<T extends Tag<T>> extends IInstance<T> {
    default T withOnseeked(final String onseeked_) {
        return self().attr("onseeked", onseeked_);
    }

    default T withCondOnseeked(final boolean enable, final String onseeked_) {
        if (enable) {
            self().attr("onseeked", onseeked_);
        }
        return self();
    }
}
