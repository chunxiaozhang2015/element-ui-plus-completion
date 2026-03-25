package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnload<T extends Tag<T>> extends IInstance<T> {
    default T withOnload(final String onload_) {
        return self().attr("onload", onload_);
    }

    default T withCondOnload(final boolean enable, final String onload_) {
        if (enable) {
            self().attr("onload", onload_);
        }
        return self();
    }
}
