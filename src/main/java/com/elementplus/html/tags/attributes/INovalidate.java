package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface INovalidate<T extends Tag<T>> extends IInstance<T> {
    default T isNovalidate() {
        self().attr("novalidate");
        return self();
    }

    default T withCondNovalidate(final boolean enable) {
        if (enable) {
            self().attr("novalidate");
        }
        return self();
    }
}
