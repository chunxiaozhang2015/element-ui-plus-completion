package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IAutoplay<T extends Tag<T>> extends IInstance<T> {
    default T isAutoplay() {
        self().attr("autoplay");
        return self();
    }

    default T withCondAutoplay(final boolean enable) {
        if (enable) {
            self().attr("autoplay");
        }
        return self();
    }
}
