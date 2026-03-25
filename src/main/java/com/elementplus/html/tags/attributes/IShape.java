package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IShape<T extends Tag<T>> extends IInstance<T> {
    default T withShape(final String shape_) {
        return self().attr("shape", shape_);
    }

    default T withCondShape(final boolean enable, final String shape_) {
        if (enable) {
            self().attr("shape", shape_);
        }
        return self();
    }
}
