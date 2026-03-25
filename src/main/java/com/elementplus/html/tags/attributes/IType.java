package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IType<T extends Tag<T>> extends IInstance<T> {
    default T withType(final String type_) {
        return self().attr("type", type_);
    }

    default T withCondType(final boolean enable, final String type_) {
        if (enable) {
            self().attr("type", type_);
        }
        return self();
    }
}
