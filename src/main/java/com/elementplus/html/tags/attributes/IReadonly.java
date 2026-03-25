package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IReadonly<T extends Tag<T>> extends IInstance<T> {
    default T isReadonly() {
        self().attr("readonly");
        return self();
    }

    default T withCondReadonly(final boolean enable) {
        if (enable) {
            self().attr("readonly");
        }
        return self();
    }
}
