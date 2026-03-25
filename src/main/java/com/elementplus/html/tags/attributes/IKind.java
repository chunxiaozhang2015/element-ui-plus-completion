package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IKind<T extends Tag<T>> extends IInstance<T> {
    default T withKind(final String kind_) {
        return self().attr("kind", kind_);
    }

    default T withCondKind(final boolean enable, final String kind_) {
        if (enable) {
            self().attr("kind", kind_);
        }
        return self();
    }
}
