package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface ICite<T extends Tag<T>> extends IInstance<T> {
    default T withCite(final String cite_) {
        return self().attr("cite", cite_);
    }

    default T withCondCite(final boolean enable, final String cite_) {
        if (enable) {
            self().attr("cite", cite_);
        }
        return self();
    }
}
