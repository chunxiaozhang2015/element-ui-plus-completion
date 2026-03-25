package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IRequired<T extends Tag<T>> extends IInstance<T> {
    default T isRequired() {
        self().attr("required");
        return self();
    }

    default T withCondRequired(final boolean enable) {
        if (enable) {
            self().attr("required");
        }
        return self();
    }
}
