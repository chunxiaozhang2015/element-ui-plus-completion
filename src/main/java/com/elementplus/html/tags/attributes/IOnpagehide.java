package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnpagehide<T extends Tag<T>> extends IInstance<T> {
    default T withOnpagehide(final String onpagehide_) {
        return self().attr("onpagehide", onpagehide_);
    }

    default T withCondOnpagehide(final boolean enable, final String onpagehide_) {
        if (enable) {
            self().attr("onpagehide", onpagehide_);
        }
        return self();
    }
}
