package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IAlt<T extends Tag<T>> extends IInstance<T> {
    default T withAlt(final String alt_) {
        return self().attr("alt", alt_);
    }

    default T withCondAlt(final boolean enable, final String alt_) {
        if (enable) {
            self().attr("alt", alt_);
        }
        return self();
    }
}
