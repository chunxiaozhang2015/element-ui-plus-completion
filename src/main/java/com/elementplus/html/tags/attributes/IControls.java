package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IControls<T extends Tag<T>> extends IInstance<T> {
    default T isControls() {
        self().attr("controls");
        return self();
    }

    default T withCondControls(final boolean enable) {
        if (enable) {
            self().attr("controls");
        }
        return self();
    }
}
