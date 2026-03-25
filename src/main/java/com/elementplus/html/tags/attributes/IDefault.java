package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IDefault<T extends Tag<T>> extends IInstance<T> {
    default T isDefault() {
        self().attr("default");
        return self();
    }

    default T withCondDefault(final boolean enable) {
        if (enable) {
            self().attr("default");
        }
        return self();
    }
}
