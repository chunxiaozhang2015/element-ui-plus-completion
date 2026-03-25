package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnplaying<T extends Tag<T>> extends IInstance<T> {
    default T withOnplaying(final String onplaying_) {
        return self().attr("onplaying", onplaying_);
    }

    default T withCondOnplaying(final boolean enable, final String onplaying_) {
        if (enable) {
            self().attr("onplaying", onplaying_);
        }
        return self();
    }
}
