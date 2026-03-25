package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IAutofocus<T extends Tag<T>> extends IInstance<T> {
    default T isAutofocus() {
        self().attr("autofocus");
        return self();
    }

    default T withCondAutofocus(final boolean enable) {
        if (enable) {
            self().attr("autofocus");
        }
        return self();
    }
}
