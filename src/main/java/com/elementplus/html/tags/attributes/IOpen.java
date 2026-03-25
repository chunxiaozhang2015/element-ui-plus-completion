package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOpen<T extends Tag<T>> extends IInstance<T> {
    default T isOpen() {
        self().attr("open");
        return self();
    }

    default T withCondOpen(final boolean enable) {
        if (enable) {
            self().attr("open");
        }
        return self();
    }
}
