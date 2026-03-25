package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface ISizes<T extends Tag<T>> extends IInstance<T> {
    default T withSizes(final String sizes_) {
        return self().attr("sizes", sizes_);
    }

    default T withCondSizes(final boolean enable, final String sizes_) {
        if (enable) {
            self().attr("sizes", sizes_);
        }
        return self();
    }
}
