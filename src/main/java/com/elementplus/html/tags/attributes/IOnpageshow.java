package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnpageshow<T extends Tag<T>> extends IInstance<T> {
    default T withOnpageshow(final String onpageshow_) {
        return self().attr("onpageshow", onpageshow_);
    }

    default T withCondOnpageshow(final boolean enable, final String onpageshow_) {
        if (enable) {
            self().attr("onpageshow", onpageshow_);
        }
        return self();
    }
}
