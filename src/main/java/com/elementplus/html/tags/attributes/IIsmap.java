package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IIsmap<T extends Tag<T>> extends IInstance<T> {
    default T isIsmap() {
        self().attr("ismap");
        return self();
    }

    default T withCondIsmap(final boolean enable) {
        if (enable) {
            self().attr("ismap");
        }
        return self();
    }
}
