package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IStart<T extends Tag<T>> extends IInstance<T> {
    default T withStart(final String start_) {
        return self().attr("start", start_);
    }

    default T withCondStart(final boolean enable, final String start_) {
        if (enable) {
            self().attr("start", start_);
        }
        return self();
    }
}
