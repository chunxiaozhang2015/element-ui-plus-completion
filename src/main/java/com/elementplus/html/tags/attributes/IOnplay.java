package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnplay<T extends Tag<T>> extends IInstance<T> {
    default T withOnplay(final String onplay_) {
        return self().attr("onplay", onplay_);
    }

    default T withCondOnplay(final boolean enable, final String onplay_) {
        if (enable) {
            self().attr("onplay", onplay_);
        }
        return self();
    }
}
