package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IRows<T extends Tag<T>> extends IInstance<T> {
    default T withRows(final String rows_) {
        return self().attr("rows", rows_);
    }

    default T withCondRows(final boolean enable, final String rows_) {
        if (enable) {
            self().attr("rows", rows_);
        }
        return self();
    }
}
