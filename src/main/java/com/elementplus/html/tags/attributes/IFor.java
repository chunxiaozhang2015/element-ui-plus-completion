package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IFor<T extends Tag<T>> extends IInstance<T> {
    default T withFor(final String for_) {
        return self().attr("for", for_);
    }

    default T withCondFor(final boolean enable, final String for_) {
        if (enable) {
            self().attr("for", for_);
        }
        return self();
    }
}
