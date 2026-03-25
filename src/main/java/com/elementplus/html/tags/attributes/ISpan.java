package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface ISpan<T extends Tag<T>> extends IInstance<T> {
    default T withSpan(final String span_) {
        return self().attr("span", span_);
    }

    default T withCondSpan(final boolean enable, final String span_) {
        if (enable) {
            self().attr("span", span_);
        }
        return self();
    }
}
