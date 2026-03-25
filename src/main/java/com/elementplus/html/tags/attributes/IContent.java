package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IContent<T extends Tag<T>> extends IInstance<T> {
    default T withContent(final String content_) {
        return self().attr("content", content_);
    }

    default T withCondContent(final boolean enable, final String content_) {
        if (enable) {
            self().attr("content", content_);
        }
        return self();
    }
}
