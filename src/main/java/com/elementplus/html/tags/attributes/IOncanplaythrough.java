package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOncanplaythrough<T extends Tag<T>> extends IInstance<T> {
    default T withOncanplaythrough(final String oncanplaythrough_) {
        return self().attr("oncanplaythrough", oncanplaythrough_);
    }

    default T withCondOncanplaythrough(final boolean enable, final String oncanplaythrough_) {
        if (enable) {
            self().attr("oncanplaythrough", oncanplaythrough_);
        }
        return self();
    }
}
