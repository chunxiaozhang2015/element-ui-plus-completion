package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface ILabel<T extends Tag<T>> extends IInstance<T> {
    default T withLabel(final String label_) {
        return self().attr("label", label_);
    }

    default T withCondLabel(final boolean enable, final String label_) {
        if (enable) {
            self().attr("label", label_);
        }
        return self();
    }
}
