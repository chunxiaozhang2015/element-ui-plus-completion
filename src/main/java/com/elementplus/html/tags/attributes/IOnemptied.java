package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnemptied<T extends Tag<T>> extends IInstance<T> {
    default T withOnemptied(final String onemptied_) {
        return self().attr("onemptied", onemptied_);
    }

    default T withCondOnemptied(final boolean enable, final String onemptied_) {
        if (enable) {
            self().attr("onemptied", onemptied_);
        }
        return self();
    }
}
