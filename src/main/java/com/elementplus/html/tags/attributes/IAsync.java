package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IAsync<T extends Tag<T>> extends IInstance<T> {
    default T isAsync() {
        self().attr("async");
        return self();
    }

    default T withCondAsync(final boolean enable) {
        if (enable) {
            self().attr("async");
        }
        return self();
    }
}
