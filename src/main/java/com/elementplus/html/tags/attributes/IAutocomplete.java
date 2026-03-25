package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IAutocomplete<T extends Tag<T>> extends IInstance<T> {
    default T isAutocomplete() {
        self().attr("autocomplete", "on");
        return self();
    }

    default T withCondAutocomplete(final boolean enable) {
        if (enable) {
            self().attr("autocomplete", "on");
        }
        return self();
    }
}
