package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface ICoords<T extends Tag<T>> extends IInstance<T> {
    default T withCoords(final String coords_) {
        return self().attr("coords", coords_);
    }

    default T withCondCoords(final boolean enable, final String coords_) {
        if (enable) {
            self().attr("coords", coords_);
        }
        return self();
    }
}
