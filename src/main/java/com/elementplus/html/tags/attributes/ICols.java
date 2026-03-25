package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface ICols<T extends Tag<T>> extends IInstance<T> {
    default T withCols(final String cols_) {
        return self().attr("cols", cols_);
    }

    default T withCondCols(final boolean enable, final String cols_) {
        if (enable) {
            self().attr("cols", cols_);
        }
        return self();
    }
}
