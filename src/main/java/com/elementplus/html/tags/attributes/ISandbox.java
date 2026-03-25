package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface ISandbox<T extends Tag<T>> extends IInstance<T> {
    default T isSandbox() {
        self().attr("sandbox");
        return self();
    }

    default T withCondSandbox(final boolean enable) {
        if (enable) {
            self().attr("sandbox");
        }
        return self();
    }
}
