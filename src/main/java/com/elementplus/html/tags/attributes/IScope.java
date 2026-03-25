package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IScope<T extends Tag<T>> extends IInstance<T> {
    default T withScope(final String scope_) {
        return self().attr("scope", scope_);
    }

    default T withCondScope(final boolean enable, final String scope_) {
        if (enable) {
            self().attr("scope", scope_);
        }
        return self();
    }
}
