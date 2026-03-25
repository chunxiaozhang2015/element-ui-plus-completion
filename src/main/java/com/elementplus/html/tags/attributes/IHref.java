package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IHref<T extends Tag<T>> extends IInstance<T> {
    default T withHref(final String href_) {
        return self().attr("href", href_);
    }

    default T withCondHref(final boolean enable, final String href_) {
        if (enable) {
            self().attr("href", href_);
        }
        return self();
    }
}
