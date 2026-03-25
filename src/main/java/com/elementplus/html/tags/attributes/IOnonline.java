package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnonline<T extends Tag<T>> extends IInstance<T> {
    default T withOnonline(final String ononline_) {
        return self().attr("ononline", ononline_);
    }

    default T withCondOnonline(final boolean enable, final String ononline_) {
        if (enable) {
            self().attr("ononline", ononline_);
        }
        return self();
    }
}
