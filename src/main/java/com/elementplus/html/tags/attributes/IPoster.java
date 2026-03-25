package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IPoster<T extends Tag<T>> extends IInstance<T> {
    default T withPoster(final String poster_) {
        return self().attr("poster", poster_);
    }

    default T withCondPoster(final boolean enable, final String poster_) {
        if (enable) {
            self().attr("poster", poster_);
        }
        return self();
    }
}
