package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface ILoop<T extends Tag<T>> extends IInstance<T> {
    default T isLoop() {
        self().attr("loop");
        return self();
    }

    default T withCondLoop(final boolean enable) {
        if (enable) {
            self().attr("loop");
        }
        return self();
    }
}
