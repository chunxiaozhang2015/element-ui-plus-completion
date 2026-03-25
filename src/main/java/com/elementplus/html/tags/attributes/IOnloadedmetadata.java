package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnloadedmetadata<T extends Tag<T>> extends IInstance<T> {
    default T withOnloadedmetadata(final String onloadedmetadata_) {
        return self().attr("onloadedmetadata", onloadedmetadata_);
    }

    default T withCondOnloadedmetadata(final boolean enable, final String onloadedmetadata_) {
        if (enable) {
            self().attr("onloadedmetadata", onloadedmetadata_);
        }
        return self();
    }
}
