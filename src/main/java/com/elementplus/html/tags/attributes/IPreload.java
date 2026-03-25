package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IPreload<T extends Tag<T>> extends IInstance<T> {
    default T withPreload(final String preload_) {
        return self().attr("preload", preload_);
    }

    default T withCondPreload(final boolean enable, final String preload_) {
        if (enable) {
            self().attr("preload", preload_);
        }
        return self();
    }
}
