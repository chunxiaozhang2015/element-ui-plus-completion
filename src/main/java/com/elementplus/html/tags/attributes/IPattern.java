package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IPattern<T extends Tag<T>> extends IInstance<T> {
    default T withPattern(final String pattern_) {
        return self().attr("pattern", pattern_);
    }

    default T withCondPattern(final boolean enable, final String pattern_) {
        if (enable) {
            self().attr("pattern", pattern_);
        }
        return self();
    }
}
