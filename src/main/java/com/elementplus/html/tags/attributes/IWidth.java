package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IWidth<T extends Tag<T>> extends IInstance<T> {
    default T withWidth(final String width_) {
        return self().attr("width", width_);
    }

    default T withCondWidth(final boolean enable, final String width_) {
        if (enable) {
            self().attr("width", width_);
        }
        return self();
    }
}
