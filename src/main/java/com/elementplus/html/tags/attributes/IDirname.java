package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IDirname<T extends Tag<T>> extends IInstance<T> {
    default T withDirname(final String dirname_) {
        return self().attr("dirname", dirname_);
    }

    default T withCondDirname(final boolean enable, final String dirname_) {
        if (enable) {
            self().attr("dirname", dirname_);
        }
        return self();
    }
}
