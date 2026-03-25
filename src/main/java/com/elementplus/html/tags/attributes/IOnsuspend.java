package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnsuspend<T extends Tag<T>> extends IInstance<T> {
    default T withOnsuspend(final String onsuspend_) {
        return self().attr("onsuspend", onsuspend_);
    }

    default T withCondOnsuspend(final boolean enable, final String onsuspend_) {
        if (enable) {
            self().attr("onsuspend", onsuspend_);
        }
        return self();
    }
}
