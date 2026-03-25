package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IDisabled<T extends Tag<T>> extends IInstance<T> {
    default T isDisabled() {
        self().attr("disabled");
        return self();
    }

    default T withCondDisabled(final boolean enable) {
        if (enable) {
            self().attr("disabled");
        }
        return self();
    }
}
