package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IDefer<T extends Tag<T>> extends IInstance<T> {
    default T isDefer() {
        self().attr("defer");
        return self();
    }

    default T withCondDefer(final boolean enable) {
        if (enable) {
            self().attr("defer");
        }
        return self();
    }
}
