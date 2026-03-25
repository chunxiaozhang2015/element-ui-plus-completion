package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IMethod<T extends Tag<T>> extends IInstance<T> {
    default T withMethod(final String method_) {
        return self().attr("method", method_);
    }

    default T withCondMethod(final boolean enable, final String method_) {
        if (enable) {
            self().attr("method", method_);
        }
        return self();
    }
}
