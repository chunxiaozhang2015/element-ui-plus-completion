package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOncanplay<T extends Tag<T>> extends IInstance<T> {
    default T withOncanplay(final String oncanplay_) {
        return self().attr("oncanplay", oncanplay_);
    }

    default T withCondOncanplay(final boolean enable, final String oncanplay_) {
        if (enable) {
            self().attr("oncanplay", oncanplay_);
        }
        return self();
    }
}
