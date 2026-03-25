package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IRel<T extends Tag<T>> extends IInstance<T> {
    default T withRel(final String rel_) {
        return self().attr("rel", rel_);
    }

    default T withCondRel(final boolean enable, final String rel_) {
        if (enable) {
            self().attr("rel", rel_);
        }
        return self();
    }
}
