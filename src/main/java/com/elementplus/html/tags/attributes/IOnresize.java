package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnresize<T extends Tag<T>> extends IInstance<T> {
    default T withOnresize(final String onresize_) {
        return self().attr("onresize", onresize_);
    }

    default T withCondOnresize(final boolean enable, final String onresize_) {
        if (enable) {
            self().attr("onresize", onresize_);
        }
        return self();
    }
}
