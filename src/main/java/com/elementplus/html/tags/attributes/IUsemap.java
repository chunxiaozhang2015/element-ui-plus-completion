package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IUsemap<T extends Tag<T>> extends IInstance<T> {
    default T withUsemap(final String usemap_) {
        return self().attr("usemap", usemap_);
    }

    default T withCondUsemap(final boolean enable, final String usemap_) {
        if (enable) {
            self().attr("usemap", usemap_);
        }
        return self();
    }
}
