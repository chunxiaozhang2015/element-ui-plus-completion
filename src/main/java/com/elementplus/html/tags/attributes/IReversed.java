package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IReversed<T extends Tag<T>> extends IInstance<T> {
    default T isReversed() {
        self().attr("reversed");
        return self();
    }

    default T withCondReversed(final boolean enable) {
        if (enable) {
            self().attr("reversed");
        }
        return self();
    }
}
