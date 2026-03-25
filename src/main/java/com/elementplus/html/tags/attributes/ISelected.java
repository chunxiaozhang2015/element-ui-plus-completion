package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface ISelected<T extends Tag<T>> extends IInstance<T> {
    default T isSelected() {
        self().attr("selected");
        return self();
    }

    default T withCondSelected(final boolean enable) {
        if (enable) {
            self().attr("selected");
        }
        return self();
    }
}
